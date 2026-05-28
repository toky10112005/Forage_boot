package com.example.Forage.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonBackReference;
import java.util.ArrayList;
import java.util.List;
//import com.example.Forage.model.RegionModel;

@Entity
@Table(name = "`District`")
public class DistrictModel {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", nullable = false)
	private Long id;

	@Column(name = "nom", length = 255)
	private String libelle;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_region", nullable = false)
	@JsonBackReference("region-districts")
	private RegionModel region;

	@OneToMany(mappedBy = "district", cascade = CascadeType.ALL, orphanRemoval = true)
	@JsonManagedReference("district-communes")
	private List<CommuneModel> communes = new ArrayList<>();

	public DistrictModel() {}

	public DistrictModel(String libelle, RegionModel region) {
		this.libelle = libelle;
		this.region = region;
	}

	public Long getId() { return id; }
	public String getLibelle() { return libelle; }
	public RegionModel getRegion() { return region; }
	public List<CommuneModel> getCommunes() { return communes; }

    public void setId(Long id) { this.id = id; }
	public void setLibelle(String libelle) { this.libelle = libelle; }
	public void setRegion(RegionModel region) { this.region = region; }
	public void setCommunes(List<CommuneModel> communes) { this.communes = communes; }
}
