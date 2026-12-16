package com.projetdvd.servlets;

import com.projetdvd.dao.DvdDao;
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

@WebServlet("/dvd/supprimer")
public class DvdSupprimerServlet extends HttpServlet {

    private final DvdDao dvdDao = new DvdDao();


    /**
     * Affiche la confirmation de suppression.
     */
    @Override
    protected void doGet(
            HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        /*
         * ============================
         * UTILISATEUR CONNECTÉ
         * ============================
         */

        Utilisateur utilisateurConnecte =
                getUtilisateurConnecte(req, resp);

        if (utilisateurConnecte == null) {
            return;
        }


        /*
         * ============================
         * ID DU DVD
         * ============================
         */

        Long id = lireId(req, resp);

        if (id == null) {
            return;
        }


        /*
         * ============================
         * RECHERCHE DU DVD
         * ============================
         */

        Dvd dvd = dvdDao.findById(id);

        if (dvd == null) {

            resp.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "DVD introuvable."
            );

            return;
        }


        /*
         * ============================
         * SÉCURITÉ
         *
         * Seul le propriétaire du DVD
         * peut le supprimer.
         * ============================
         */

        if (!estProprietaire(
                dvd,
                utilisateurConnecte)) {

            resp.sendError(
                    HttpServletResponse.SC_FORBIDDEN,
                    "Vous n'êtes pas autorisé à supprimer ce DVD."
            );

            return;
        }


        /*
         * ============================
         * THYMELEAF
         * ============================
         */

        TemplateEngine engine =
                (TemplateEngine) getServletContext()
                        .getAttribute("thymeleafEngine");

        if (engine == null) {

            throw new ServletException(
                    "Le moteur Thymeleaf n'est pas configuré."
            );
        }


        resp.setContentType(
                "text/html;charset=UTF-8"
        );

        resp.setCharacterEncoding("UTF-8");


        Context context =
                new Context(req.getLocale());

        context.setVariable(
                "dvd",
                dvd
        );

        context.setVariable(
                "utilisateurConnecte",
                utilisateurConnecte
        );


        engine.process(
                "dvd-supprimer",
                context,
                resp.getWriter()
        );
    }


    /**
     * Effectue réellement la suppression.
     */
    @Override
    protected void doPost(
            HttpServletRequest req,
            HttpServletResponse resp)
            throws IOException {

        /*
         * ============================
         * UTILISATEUR CONNECTÉ
         * ============================
         */

        Utilisateur utilisateurConnecte =
                getUtilisateurConnecte(req, resp);

        if (utilisateurConnecte == null) {
            return;
        }


        /*
         * ============================
         * ID DU DVD
         * ============================
         */

        Long id = lireId(req, resp);

        if (id == null) {
            return;
        }


        /*
         * ============================
         * RECHERCHE DU DVD
         * ============================
         */

        Dvd dvd = dvdDao.findById(id);

        if (dvd == null) {

            resp.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "DVD introuvable."
            );

            return;
        }


        /*
         * ============================
         * SÉCURITÉ
         *
         * IMPORTANT :
         * on revérifie également dans
         * le POST.
         *
         * Il ne faut jamais faire
         * confiance uniquement au GET
         * ou au bouton HTML.
         * ============================
         */

        if (!estProprietaire(
                dvd,
                utilisateurConnecte)) {

            resp.sendError(
                    HttpServletResponse.SC_FORBIDDEN,
                    "Vous n'êtes pas autorisé à supprimer ce DVD."
            );

            return;
        }


        /*
         * ============================
         * SUPPRESSION PHYSIQUE
         * ============================
         */

        dvdDao.delete(id);


        /*
         * ============================
         * REDIRECTION
         * ============================
         */

        resp.sendRedirect(
                req.getContextPath() +
                        "/dvd/liste"
        );
    }


    /**
     * Retourne l'utilisateur connecté.
     */
    private Utilisateur getUtilisateurConnecte(
            HttpServletRequest req,
            HttpServletResponse resp)
            throws IOException {

        HttpSession session =
                req.getSession(false);

        if (session == null ||
                session.getAttribute(
                        "utilisateurConnecte") == null) {

            resp.sendRedirect(
                    req.getContextPath() +
                            "/login"
            );

            return null;
        }

        return (Utilisateur)
                session.getAttribute(
                        "utilisateurConnecte"
                );
    }


    /**
     * Vérifie que l'utilisateur connecté
     * est réellement le propriétaire du DVD.
     */
    private boolean estProprietaire(
            Dvd dvd,
            Utilisateur utilisateur) {

        if (dvd == null ||
                utilisateur == null ||
                utilisateur.getId() == null ||
                dvd.getProprietaire() == null ||
                dvd.getProprietaire().getId() == null) {

            return false;
        }

        return dvd.getProprietaire()
                .getId()
                .equals(
                        utilisateur.getId()
                );
    }


    /**
     * Vérifie que l'identifiant reçu est valide.
     */
    private Long lireId(
            HttpServletRequest req,
            HttpServletResponse resp)
            throws IOException {

        String valeur =
                req.getParameter("id");

        if (valeur == null ||
                valeur.isBlank()) {

            resp.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Identifiant du DVD manquant."
            );

            return null;
        }

        try {

            return Long.parseLong(
                    valeur.trim()
            );

        } catch (NumberFormatException e) {

            resp.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Identifiant du DVD invalide."
            );

            return null;
        }
    }
}