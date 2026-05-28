package com.example.Forage.model;


import jakarta.persistence.*;
//import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Table(name = "`Commune`")
public class CommuneModel {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", nullable = false)
	private Long id;

	@Column(name = "libelle", nullable = false)
	private String libelle;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_district", nullable = false)
	@JsonBackReference("district-communes")
	private DistrictModel district;

	public CommuneModel() {}

	public CommuneModel(String libelle, DistrictModel district) {
		this.libelle = libelle;
		this.district = district;
	}

	public Long getId() {return id;}
	public String getLibelle() {return libelle;}
	public DistrictModel getDistrict() {return district;}
	// public List<DemandeModel> getDemandes() {return demandes;}

    public void setId(Long id) { this.id = id; }
	public void setLibelle(String libelle) {this.libelle = libelle;}
	public void setDistrict(DistrictModel district) {this.district = district;}
	// public void setDemandes(List<DemandeModel> demandes) {this.demandes = demandes;}
}
