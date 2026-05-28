package com.example.Forage.controller;

import com.example.Forage.model.CommuneModel;
import com.example.Forage.model.DemandeModel;
import com.example.Forage.model.DistrictModel;
import com.example.Forage.model.LieuForageModel;
import com.example.Forage.model.DemandeStatusModel;

import com.example.Forage.repository.CommuneRepository;
import com.example.Forage.repository.DistrictRepository;
import com.example.Forage.repository.RegionRepository;
import com.example.Forage.repository.LieuForageRepository;
import com.example.Forage.repository.DemandeRepository;
import com.example.Forage.repository.DemandeStatusRepository;
import com.example.Forage.repository.StatusRepository;
import com.example.Forage.repository.EmployeeRepository;

//import org.apache.catalina.Session;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.servlet.http.HttpSession;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Controller
@RequestMapping("/demande")
public class DemandeController {
        private final RegionRepository regionRepository;
        private final DistrictRepository districtRepository;
        private final CommuneRepository communeRepository;
        private final LieuForageRepository LieuForageRepository;
        private final DemandeRepository demandeRepository;
        private final DemandeStatusRepository demandeStatusRepository;
        private final StatusRepository statusRepository;
        private final EmployeeRepository employeeRepository;
        public DemandeController(
                RegionRepository regionRepository,
                DistrictRepository districtRepository,
                CommuneRepository communeRepository,
                LieuForageRepository LieuForageRepository,
                DemandeRepository demandeRepository,
                DemandeStatusRepository demandeStatusRepository,
                StatusRepository statusRepository,
                EmployeeRepository employeeRepository) {
            this.regionRepository = regionRepository;
            this.districtRepository = districtRepository;
            this.communeRepository = communeRepository;
            this.LieuForageRepository = LieuForageRepository;
            this.demandeRepository = demandeRepository;
            this.demandeStatusRepository = demandeStatusRepository;
            this.statusRepository = statusRepository;
            this.employeeRepository = employeeRepository;
        }


    @GetMapping("/index")
    public String index1(Model model) {
        model.addAttribute("regions", regionRepository.findAll());
        return "demande";
    }

    @GetMapping({"", "/"})
    public String index(Model model) {
        model.addAttribute("regions", regionRepository.findAll());
        return "demande";
    }

   
    @GetMapping("/districts")
    @ResponseBody
    public String districts(@RequestParam Long regionId) {
        List<DistrictModel> districts = districtRepository.findByRegionId(regionId);
        return buildOptions(districts, "-- Selectionner un district --");
    }

    @GetMapping("/communes")
    @ResponseBody
    public String communes(@RequestParam Long districtId) {
        List<CommuneModel> communes = communeRepository.findByDistrictId(districtId);
        return buildOptions(communes, "-- Selectionner une commune --");
    }

    private String buildOptions(List<?> items, String placeholder) {
        StringBuilder html = new StringBuilder();
        html.append("<option value=\"\">").append(placeholder).append("</option>");

        for (Object item : items) {
            if (item instanceof DistrictModel district) {
                html.append("<option value=\"")
                        .append(district.getId())
                        .append("\">")
                        .append(district.getLibelle())
                        .append("</option>");
            } else if (item instanceof CommuneModel commune) {
                html.append("<option value=\"")
                        .append(commune.getId())
                        .append("\">")
                        .append(commune.getLibelle())
                        .append("</option>");
            }
        }

        return html.toString();
    }

    @PostMapping("/create")
@Transactional // Sécurise toutes les insertions : tout passe ou tout s'annule
public String save(@RequestParam String personne,
                   @RequestParam String lieu,
                   @RequestParam String date,
                   @RequestParam Long region,
                   @RequestParam Long district,
                   @RequestParam Long commune,
                   RedirectAttributes redirectAttributes,
                   HttpSession session) { // Corrigé : pas de @RequestParam ici

    // 1. Vérification de la session pour éviter le crash NullPointerException
    Object employeeIdObj = session.getAttribute("employeeId");
    if (employeeIdObj == null) {
        redirectAttributes.addFlashAttribute("errorMessage", "Votre session a expiré. Veuillez vous reconnecter.");
        return "redirect:/login";
    }
    Long employeeId = Long.valueOf(employeeIdObj.toString());

    // 2. Création et hydratation de la Demande
    DemandeModel demande = new DemandeModel();
    demande.setPersonne(personne);
    demande.setDateDemande(java.sql.Date.valueOf(date));
    demande.setLieu(lieu);
    
    // Utilisation de getReferenceById pour la performance (évite un SELECT inutile si l'ID est valide)
    demande.setRegion(regionRepository.findById(region).orElse(null));
    demande.setEmployee(employeeRepository.findById(employeeId).orElse(null));

    // 3. Sauvegarde initiale renforcée (Flush) pour obtenir l'ID immédiatement
    DemandeModel savedDemande = this.demandeRepository.saveAndFlush(demande);

    // 4. Génération et mise à jour de la référence
    String reference = String.format("DEM-%s-%05d", date.replace("-", ""), savedDemande.getId());
    savedDemande.setReference(reference);
    // Pas besoin de refaire un .save() explicite ici si tu es sous @Transactional, 
    // Hibernate détectera le changement à la fin de la méthode et fera l'UPDATE tout seul.

    // 5. Création du Lieu de Forage
    LieuForageModel lieuForage = new LieuForageModel(region, district, commune);
    // Attention : stocker un ID d'une autre table en tant qu'int/Long brut (idDemande) casse le principe des relations JPA.
    // Idéalement, LieuForageModel devrait avoir un attribut @OneToOne ou @ManyToOne "DemandeModel demande".
    lieuForage.setIdDemande(savedDemande.getId().intValue()); 
    this.LieuForageRepository.save(lieuForage);

    // 6. Historisation du statut initial (Ex: Statut 1 = Créé / En attente)
    DemandeStatusModel demandeStatus = new DemandeStatusModel();
    demandeStatus.setDemande(savedDemande);
    demandeStatus.setStatus(statusRepository.findById(1L).orElse(null));
    demandeStatus.setDatemutation(java.sql.Date.valueOf(date));
    this.demandeStatusRepository.save(demandeStatus);

    // 7. Message de succès et redirection
    redirectAttributes.addFlashAttribute("successMessage", "La demande a été enregistrée avec succès. Référence: " + reference);
    
    return "redirect:/demande/liste";
}

    @GetMapping("/liste")
    public String liste(Model model) {
        List<DemandeModel> demandes = demandeRepository.findAll();
        model.addAttribute("demandes", demandes);
        return "liste_demande";
    }
    
}
