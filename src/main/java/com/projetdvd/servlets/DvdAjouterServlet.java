package com.projetdvd.servlets;

import com.projetdvd.dao.DvdDao;
import com.projetdvd.model.Categorie;
import com.projetdvd.model.Dvd;
import com.projetdvd.model.Utilisateur;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.LocalDateTime;

@WebServlet("/dvd/ajouter")
public class DvdAjouterServlet extends HttpServlet {

    private final DvdDao dvdDao = new DvdDao();

    @Override
    protected void doGet(
            HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        afficherFormulaire(req, resp, null);
    }


    @Override
    protected void doPost(
            HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        // ==========================================
        // 1. Utilisateur connecté
        // ==========================================

        HttpSession session = req.getSession(false);

        if (session == null ||
                session.getAttribute("utilisateurConnecte") == null) {

            resp.sendRedirect(
                    req.getContextPath() + "/login"
            );
            return;
        }

        Utilisateur utilisateur =
                (Utilisateur) session.getAttribute(
                        "utilisateurConnecte"
                );


        // ==========================================
        // 2. Titre français
        // ==========================================

        String titreFrancais =
                nettoyer(req.getParameter("titreFrancais"));

        if (titreFrancais == null) {

            afficherFormulaire(
                    req,
                    resp,
                    "Le titre français est obligatoire."
            );
            return;
        }

        if (titreFrancais.length() > 255) {

            afficherFormulaire(
                    req,
                    resp,
                    "Le titre français ne peut pas dépasser 255 caractères."
            );
            return;
        }


        // ==========================================
        // 3. Titre français unique
        // ==========================================

        if (dvdDao.existeTitreFrancais(titreFrancais)) {

            afficherFormulaire(
                    req,
                    resp,
                    "Un DVD avec le titre français \"" +
                            titreFrancais +
                            "\" existe déjà."
            );
            return;
        }


        // ==========================================
        // 4. Titre original
        // ==========================================

        String titreOriginal =
                nettoyer(req.getParameter("titreOriginal"));

        if (titreOriginal != null &&
                titreOriginal.length() > 255) {

            afficherFormulaire(
                    req,
                    resp,
                    "Le titre original ne peut pas dépasser 255 caractères."
            );
            return;
        }


        // ==========================================
        // 5. Année de sortie
        // ==========================================

        Integer anneeSortie;

        try {

            anneeSortie = lireEntierFacultatif(
                    req.getParameter("anneeSortie")
            );

        } catch (NumberFormatException e) {

            afficherFormulaire(
                    req,
                    resp,
                    "L'année de sortie doit être un nombre entier."
            );
            return;
        }

        if (anneeSortie != null &&
                (anneeSortie < 1888 ||
                        anneeSortie > 2100)) {

            afficherFormulaire(
                    req,
                    resp,
                    "L'année de sortie doit être comprise entre 1888 et 2100."
            );
            return;
        }


        // ==========================================
        // 6. Catégorie
        // ==========================================

        Categorie categorie = null;

        String categorieTexte =
                nettoyer(req.getParameter("categorie"));

        if (categorieTexte != null) {

            try {

                categorie =
                        Categorie.valueOf(categorieTexte);

            } catch (IllegalArgumentException e) {

                afficherFormulaire(
                        req,
                        resp,
                        "La catégorie sélectionnée est invalide."
                );
                return;
            }
        }


        // ==========================================
        // 7. Durée
        // ==========================================

        Integer dureeMinutes;

        try {

            dureeMinutes = lireEntierFacultatif(
                    req.getParameter("dureeMinutes")
            );

        } catch (NumberFormatException e) {

            afficherFormulaire(
                    req,
                    resp,
                    "La durée doit être un nombre entier."
            );
            return;
        }

        if (dureeMinutes != null &&
                (dureeMinutes < 1 ||
                        dureeMinutes > 10000)) {

            afficherFormulaire(
                    req,
                    resp,
                    "La durée doit être comprise entre 1 et 10000 minutes."
            );
            return;
        }


        // ==========================================
        // 8. Nombre de disques
        // ==========================================

        Integer nbDisques;

        try {

            nbDisques = lireEntierFacultatif(
                    req.getParameter("nbDisques")
            );

        } catch (NumberFormatException e) {

            afficherFormulaire(
                    req,
                    resp,
                    "Le nombre de disques doit être un nombre entier."
            );
            return;
        }

        if (nbDisques != null &&
                (nbDisques < 1 ||
                        nbDisques > 100)) {

            afficherFormulaire(
                    req,
                    resp,
                    "Le nombre de disques doit être compris entre 1 et 100."
            );
            return;
        }


        // ==========================================
        // 9. Autres champs texte
        // ==========================================

        String format =
                nettoyer(req.getParameter("format"));

        String langue =
                nettoyer(req.getParameter("langue"));

        String producteur =
                nettoyer(req.getParameter("producteur"));

        String realisateur =
                nettoyer(req.getParameter("realisateur"));

        String acteursPrincipaux =
                nettoyer(req.getParameter("acteursPrincipaux"));

        String resume =
                nettoyer(req.getParameter("resume"));

        String sousTitres =
                nettoyer(req.getParameter("sousTitres"));

        String supplement1 =
                nettoyer(req.getParameter("supplement1"));

        String supplement2 =
                nettoyer(req.getParameter("supplement2"));

        String supplement3 =
                nettoyer(req.getParameter("supplement3"));

        String imagePochette =
                nettoyer(req.getParameter("imagePochette"));


        // ==========================================
        // 10. Longueurs
        // ==========================================

        if (depasse(format, 255) ||
                depasse(langue, 255) ||
                depasse(producteur, 255) ||
                depasse(realisateur, 255) ||
                depasse(sousTitres, 255)) {

            afficherFormulaire(
                    req,
                    resp,
                    "Un des champs texte dépasse la longueur maximale autorisée."
            );
            return;
        }

        if (depasse(acteursPrincipaux, 2000)) {

            afficherFormulaire(
                    req,
                    resp,
                    "Les acteurs principaux ne peuvent pas dépasser 2000 caractères."
            );
            return;
        }

        if (depasse(resume, 3000)) {

            afficherFormulaire(
                    req,
                    resp,
                    "Le résumé ne peut pas dépasser 3000 caractères."
            );
            return;
        }

        if (depasse(supplement1, 500) ||
                depasse(supplement2, 500) ||
                depasse(supplement3, 500)) {

            afficherFormulaire(
                    req,
                    resp,
                    "Chaque supplément est limité à 500 caractères."
            );
            return;
        }

        if (depasse(imagePochette, 1000)) {

            afficherFormulaire(
                    req,
                    resp,
                    "L'URL de la pochette est trop longue."
            );
            return;
        }


        // ==========================================
        // 11. Validation URL pochette
        // ==========================================

        if (imagePochette != null &&
                !urlValide(imagePochette)) {

            afficherFormulaire(
                    req,
                    resp,
                    "L'adresse de l'image de pochette doit être une URL HTTP ou HTTPS valide."
            );
            return;
        }


        // ==========================================
        // 12. Création du DVD
        // ==========================================

        Dvd dvd = new Dvd();

        dvd.setTitreFrancais(titreFrancais);
        dvd.setTitreOriginal(titreOriginal);
        dvd.setAnneeSortie(anneeSortie);
        dvd.setCategorie(categorie);
        dvd.setDureeMinutes(dureeMinutes);

        dvd.setDvdOriginal(
                req.getParameter("dvdOriginal") != null
        );

        dvd.setFormat(format);
        dvd.setLangue(langue);
        dvd.setNbDisques(nbDisques);
        dvd.setProducteur(producteur);
        dvd.setRealisateur(realisateur);
        dvd.setActeursPrincipaux(acteursPrincipaux);
        dvd.setResume(resume);
        dvd.setSousTitres(sousTitres);

        dvd.setSupplement1(supplement1);
        dvd.setSupplement2(supplement2);
        dvd.setSupplement3(supplement3);

        dvd.setVersionEtendue(
                req.getParameter("versionEtendue") != null
        );

        dvd.setVisibleATous(
                req.getParameter("visibleATous") != null
        );

        dvd.setImagePochette(imagePochette);


        // ==========================================
        // 13. Propriétaire
        // ==========================================

        dvd.setProprietaire(utilisateur);

        // Aucun autre utilisateur ne l'a en main
        // au moment de sa création.
        dvd.setEmprunteur(null);


        // ==========================================
        // 14. Dernière mise à jour
        // ==========================================

        dvd.setDerniereMiseAJourLe(
                LocalDateTime.now()
        );

        dvd.setDerniereMiseAJourPar(
                utilisateur.getPrenom()
        );


        // ==========================================
        // 15. Sauvegarde
        // ==========================================

        dvdDao.save(dvd);


        // ==========================================
        // 16. Retour à la liste
        // ==========================================

        resp.sendRedirect(
                req.getContextPath() +
                        "/dvd/liste"
        );
    }


    /**
     * Affiche le formulaire d'ajout.
     */
    private void afficherFormulaire(
            HttpServletRequest req,
            HttpServletResponse resp,
            String erreur)
            throws ServletException, IOException {

        resp.setCharacterEncoding("UTF-8");
        resp.setContentType(
                "text/html;charset=UTF-8"
        );

        TemplateEngine engine =
                (TemplateEngine) getServletContext()
                        .getAttribute("thymeleafEngine");

        if (engine == null) {

            throw new ServletException(
                    "Le moteur Thymeleaf n'est pas configuré."
            );
        }

        Context context =
                new Context(req.getLocale());

        context.setVariable(
                "categories",
                Categorie.values()
        );

        context.setVariable(
                "contextPath",
                req.getContextPath()
        );

        context.setVariable(
                "erreur",
                erreur
        );

        engine.process(
                "dvd-ajouter",
                context,
                resp.getWriter()
        );
    }


    /**
     * Nettoie un champ texte facultatif.
     */
    private String nettoyer(String valeur) {

        if (valeur == null) {
            return null;
        }

        String resultat = valeur.trim();

        return resultat.isEmpty()
                ? null
                : resultat;
    }


    /**
     * Convertit un nombre facultatif.
     */
    private Integer lireEntierFacultatif(
            String valeur)
            throws NumberFormatException {

        String resultat = nettoyer(valeur);

        if (resultat == null) {
            return null;
        }

        return Integer.parseInt(resultat);
    }


    /**
     * Vérifie la longueur maximale.
     */
    private boolean depasse(
            String valeur,
            int maximum) {

        return valeur != null &&
                valeur.length() > maximum;
    }


    /**
     * Vérifie l'URL de la pochette.
     */
    private boolean urlValide(String valeur) {

        try {

            URI uri = new URI(valeur);

            String protocole = uri.getScheme();

            return protocole != null &&
                    (protocole.equalsIgnoreCase("http") ||
                            protocole.equalsIgnoreCase("https")) &&
                    uri.getHost() != null;

        } catch (URISyntaxException e) {

            return false;
        }
    }
}