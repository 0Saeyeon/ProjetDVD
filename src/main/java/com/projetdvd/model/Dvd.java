package com.projetdvd.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "dvd")
public class Dvd {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titreFrancais;
    private String titreOriginal;
    private Integer anneeSortie;

    @Enumerated(EnumType.STRING)
    private Categorie categorie;

    private Integer dureeMinutes;
    private boolean dvdOriginal;
    private String format;          // Normal, Panoramique, Blu-Ray
    private String langue;          // anglais, français, espagnol
    private Integer nbDisques;

    private String producteur;
    private String realisateur;

    @Column(length = 2000)
    private String acteursPrincipaux;

    @Column(length = 3000)
    private String resume;

    @Column(length = 500)
    private String supplement1;

    @Column(length = 500)
    private String supplement2;

    @Column(length = 500)
    private String supplement3;

    private String sousTitres;      // anglais, français, espagnol
    private boolean versionEtendue;
    private boolean visibleATous;

    private String imagePochette;

    @ManyToOne
    @JoinColumn(name = "proprietaire_id")
    private Utilisateur proprietaire;

    @ManyToOne
    @JoinColumn(name = "emprunteur_id")
    private Utilisateur emprunteur;

    private LocalDateTime derniereMiseAJourLe;
    private String derniereMiseAJourPar;

    public Dvd() {}

    // Getters et setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitreFrancais() { return titreFrancais; }
    public void setTitreFrancais(String titreFrancais) { this.titreFrancais = titreFrancais; }

    public String getTitreOriginal() { return titreOriginal; }
    public void setTitreOriginal(String titreOriginal) { this.titreOriginal = titreOriginal; }

    public Integer getAnneeSortie() { return anneeSortie; }
    public void setAnneeSortie(Integer anneeSortie) { this.anneeSortie = anneeSortie; }

    public Categorie getCategorie() { return categorie; }
    public void setCategorie(Categorie categorie) { this.categorie = categorie; }

    public Integer getDureeMinutes() { return dureeMinutes; }
    public void setDureeMinutes(Integer dureeMinutes) { this.dureeMinutes = dureeMinutes; }

    public boolean isDvdOriginal() { return dvdOriginal; }
    public void setDvdOriginal(boolean dvdOriginal) { this.dvdOriginal = dvdOriginal; }

    public String getFormat() { return format; }
    public void setFormat(String format) { this.format = format; }

    public String getLangue() { return langue; }
    public void setLangue(String langue) { this.langue = langue; }

    public Integer getNbDisques() { return nbDisques; }
    public void setNbDisques(Integer nbDisques) { this.nbDisques = nbDisques; }

    public String getProducteur() { return producteur; }
    public void setProducteur(String producteur) { this.producteur = producteur; }

    public String getRealisateur() { return realisateur; }
    public void setRealisateur(String realisateur) { this.realisateur = realisateur; }

    public String getActeursPrincipaux() { return acteursPrincipaux; }
    public void setActeursPrincipaux(String acteursPrincipaux) { this.acteursPrincipaux = acteursPrincipaux; }

    public String getResume() { return resume; }
    public void setResume(String resume) { this.resume = resume; }

    public String getSousTitres() { return sousTitres; }
    public void setSousTitres(String sousTitres) { this.sousTitres = sousTitres; }

    public boolean isVersionEtendue() { return versionEtendue; }
    public void setVersionEtendue(boolean versionEtendue) { this.versionEtendue = versionEtendue; }

    public boolean isVisibleATous() { return visibleATous; }
    public void setVisibleATous(boolean visibleATous) { this.visibleATous = visibleATous; }

    public String getImagePochette() { return imagePochette; }
    public void setImagePochette(String imagePochette) { this.imagePochette = imagePochette; }

    public Utilisateur getProprietaire() { return proprietaire; }
    public void setProprietaire(Utilisateur proprietaire) { this.proprietaire = proprietaire; }

    public Utilisateur getEmprunteur() { return emprunteur; }
    public void setEmprunteur(Utilisateur emprunteur) { this.emprunteur = emprunteur; }

    public LocalDateTime getDerniereMiseAJourLe() { return derniereMiseAJourLe; }
    public void setDerniereMiseAJourLe(LocalDateTime derniereMiseAJourLe) { this.derniereMiseAJourLe = derniereMiseAJourLe; }

    public String getDerniereMiseAJourPar() { return derniereMiseAJourPar; }
    public void setDerniereMiseAJourPar(String derniereMiseAJourPar) { this.derniereMiseAJourPar = derniereMiseAJourPar; }

    public String getSupplement1() {
        return supplement1;
    }

    public void setSupplement1(String supplement1) {
        this.supplement1 = supplement1;
    }

    public String getSupplement2() {
        return supplement2;
    }

    public void setSupplement2(String supplement2) {
        this.supplement2 = supplement2;
    }

    public String getSupplement3() {
        return supplement3;
    }

    public void setSupplement3(String supplement3) {
        this.supplement3 = supplement3;
    }

}

