package com.example.Forage.model;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
//import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
//import com.fasterxml.jackson.annotation.JsonManagedReference;

import java.util.Date;

@Entity
@Table(name = "`Demande`")
public class DemandeModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="id_employee",nullable=true)
    private EmployeeModel employee;

    private Date dateDemande;

    private String lieu;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="id_region",nullable=true)
    private RegionModel region;

    private String Personne;

    private String reference;


    public DemandeModel() {}

    // Le constructeur propre
public DemandeModel(EmployeeModel employee, Date dateDemande, String lieu, RegionModel region, String personne, String reference) {
    this.employee = employee;
    this.dateDemande = dateDemande;
    this.lieu = lieu;
    this.region = region;
    this.Personne = personne;
    this.reference = reference; // Ne pas oublier la référence si elle est requise
}

    public Long getId() { return id; }
    public EmployeeModel getEmployee() { return employee; }
    public Date getDateDemande() { return dateDemande; }
    public String getLieu() { return lieu; }
    public RegionModel getRegion() { return region; }
    public String getReference() { return reference; }
    public String getPersonne() { return Personne; }
    

    public void setEmployee(EmployeeModel employee) { this.employee = employee; }
    public void setDateDemande(Date dateDemande) { this.dateDemande = dateDemande; }
    public void setLieu(String lieu) { this.lieu = lieu; }
    public void setRegion(RegionModel region) { this.region = region; }
    public void setId(Long id) { this.id = id; }
    public void setIdEmployee(EmployeeModel employee) { this.employee = employee; }
    public void setIdRegion(RegionModel region) { this.region = region; }
    //public void setDate(Date date) { this.dateDemande = date; }
    public void setLieuForage(String lieu) { this.lieu = lieu; }
    public void setPersonne(EmployeeModel personne) { this.employee = personne; }
    public void setPersonne(String personne) { this.Personne = personne; }
    public void setReference(String reference) { this.reference = reference; }

}
