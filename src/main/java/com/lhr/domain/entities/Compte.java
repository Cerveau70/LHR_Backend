package com.lhr.domain.entities;

import com.lhr.domain.enums.StatutCompte;
import com.lhr.domain.enums.TypeCompte;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "comptes")
public class Compte extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    // Numéro de compte unique (ex: IBAN, ou code interne)
    @Column(nullable = false, unique = true)
    public String numero;

    // Solde du compte
    @Column(nullable = false, precision = 19, scale = 2)
    public BigDecimal solde;

    // Type de compte (par ex: COURANT, EPARGNE, etc.)
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    public TypeCompte type;

    // Statut (actif, bloqué, fermé)
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    public StatutCompte statut;

    // Propriétaire du compte (lié à Person)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "person_id", nullable = false)
    public Person proprietaire;

    @Column(name = "created_at", nullable = false, updatable = false)
    public LocalDateTime createdAt;

    @Column(name = "updated_at")
    public LocalDateTime updatedAt;

    @Column(name = "deleted_at")
    public LocalDateTime deletedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (solde == null) {
            solde = BigDecimal.ZERO;
        }
        if (statut == null) {
            statut = StatutCompte.ACTIF;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }


}

