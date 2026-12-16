package com.projetdvd.model;

import jakarta.persistence.*;

@Entity
@Table(name = "utilisateur")
public class Utilisateur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String prenom;

    @Column(nullable = false, unique = true)
    private String courriel;

    @Column(nullable = false)
    private String motDePasseHache;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    private boolean notifAjout = true;

    private boolean notifRetrait = true;

    private boolean notifAppropriation = true;

    private int nbDvdParPage = 12;


    public Utilisateur() {
    }


    // ============================
    // Getters et setters
    // ============================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }


    public String getCourriel() {
        return courriel;
    }

    public void setCourriel(String courriel) {
        this.courriel = courriel;
    }


    public String getMotDePasseHache() {
        return motDePasseHache;
    }

    public void setMotDePasseHache(String motDePasseHache) {
        this.motDePasseHache = motDePasseHache;
    }


    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }


    public boolean isNotifAjout() {
        return notifAjout;
    }

    public void setNotifAjout(boolean notifAjout) {
        this.notifAjout = notifAjout;
    }


    public boolean isNotifRetrait() {
        return notifRetrait;
    }

    public void setNotifRetrait(boolean notifRetrait) {
        this.notifRetrait = notifRetrait;
    }


    public boolean isNotifAppropriation() {
        return notifAppropriation;
    }

    public void setNotifAppropriation(boolean notifAppropriation) {
        this.notifAppropriation = notifAppropriation;
    }


    public int getNbDvdParPage() {
        return nbDvdParPage;
    }

    public void setNbDvdParPage(int nbDvdParPage) {
        this.nbDvdParPage = nbDvdParPage;
    }
}