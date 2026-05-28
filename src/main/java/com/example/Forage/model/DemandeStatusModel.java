package com.example.Forage.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
// import jakarta.persistence.Temporal;
// import jakarta.persistence.TemporalType;

import java.util.Date;

@Entity
@Table(name = "`DemandeStatus`")
public class DemandeStatusModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "demande_id", nullable = true)
    private DemandeModel demande;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "status_id", nullable = true)
    private StatusModel status;

    @Column(name = "datemutation")
    private Date datemutation;

    public DemandeStatusModel() {
    }

    public DemandeStatusModel(DemandeModel demande, StatusModel status, Date datemutation) {
        this.demande = demande;
        this.status = status;
        this.datemutation = datemutation;
    }

    public Long getId() {
        return id;
    }

    public DemandeModel getDemande() {
        return demande;
    }

    public StatusModel getStatus() {
        return status;
    }

    public Date getDatemutation() {
        return datemutation;
    }

    public void setDemande(DemandeModel demande) {
        this.demande = demande;
    }

    public void setStatus(StatusModel status) {
        this.status = status;
    }

    public void setDatemutation(Date datemutation) {
        this.datemutation = datemutation;
    }
}
