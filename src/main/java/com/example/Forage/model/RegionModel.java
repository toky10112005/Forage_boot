package com.example.Forage.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import java.util.ArrayList;
import java.util.List;
//import com.example.Forage.model.DistrictModel;

@Entity
@Table(name = "`Region`")
public class RegionModel {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", nullable = false)
	private Long id;

	@Column(name = "libelle", nullable = false, length = 255)
	private String libelle;

	@OneToMany(mappedBy = "region", cascade = CascadeType.ALL, orphanRemoval = true)
	@JsonManagedReference("region-districts")
	private List<DistrictModel> districts = new ArrayList<>(); 

    @OneToMany(mappedBy="region", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DemandeModel> demandes = new ArrayList<>();

	public RegionModel() {}

	public RegionModel(String libelle) {
		this.libelle = libelle;
	}

	public Long getId() { return id; }
	public String getLibelle() { return libelle; }
	public List<DistrictModel> getDistricts() { return districts; }

	public void setLibelle(String libelle) { this.libelle = libelle; }
	public void setDistricts(List<DistrictModel> districts) { this.districts = districts; }

    public List<DemandeModel> getDemandes() { return demandes; }
    public void setDemandes(List<DemandeModel> demandes) { this.demandes = demandes; }

    public void setId(Long id) { this.id = id; }
}
