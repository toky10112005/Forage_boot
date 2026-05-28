package com.example.Forage.model;

import jakarta.persistence.*;

@Entity
@Table(name = "`LieuForage`")
public class LieuForageModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "id_demande", nullable = false)
    private Integer idDemande;

    @Column(name = "id_region")
    private Long idRegion;

    @Column(name = "id_district")
    private Long idDistrict;

    @Column(name = "id_commune")
    private Long idCommune;

    public LieuForageModel() {}
    public LieuForageModel(Long region, Long district, Long commune) {
        this.idRegion = region;
        this.idDistrict = district;
        this.idCommune = commune;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Integer getIdDemande() { return idDemande; }
    public void setIdDemande(Integer idDemande) { this.idDemande = idDemande; }
    public Long getIdRegion() { return idRegion; }
    public void setIdRegion(Long idRegion) { this.idRegion = idRegion; }
    public Long getIdDistrict() { return idDistrict; }
    public void setIdDistrict(Long idDistrict) { this.idDistrict = idDistrict; }
    public Long getIdCommune() { return idCommune; }
    public void setIdCommune(Long idCommune) { this.idCommune = idCommune; }
}
