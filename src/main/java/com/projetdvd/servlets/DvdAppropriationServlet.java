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
import java.time.LocalDateTime;

@WebServlet("/dvd/approprier")
public class DvdAppropriationServlet extends HttpServlet {

    private final DvdDao dvdDao = new DvdDao();


    /*
     * ==========================================
     * GET
     * Affiche la confirmation d'appropriation
     * ==========================================
     */
    @Override
    protected void doGet(
            HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");


        /*
         * UTILISATEUR CONNECTÉ
         */
        Utilisateur utilisateur =
                getUtilisateurConnecte(req, resp);

        if (utilisateur == null) {
            return;
        }


        /*
         * ID DU DVD
         */
        Long id = lireId(req, resp);

        if (id == null) {
            return;
        }


        /*
         * RECHERCHE DU DVD
         */
        Dvd dvd = dvdDao.findById(id);

        if (dvd == null) {

            resp.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "DVD introuvable."
            );

            return;
        }

        // Le DVD est déjà en main de l'utilisateur connecté.
        if (dvd.getEmprunteur() != null &&
                dvd.getEmprunteur().getId() != null &&
                utilisateur.getId() != null &&
                dvd.getEmprunteur()
                        .getId()
                        .equals(utilisateur.getId())) {

            resp.sendError(
                    HttpServletResponse.SC_CONFLICT,
                    "Vous avez déjà ce DVD en main."
            );

            return;
        }


        /*
         * On empêche le propriétaire de
         * s'approprier son propre DVD.
         */
        if (dvd.getProprietaire() != null &&
                dvd.getProprietaire().getId() != null &&
                utilisateur.getId() != null &&
                dvd.getProprietaire()
                        .getId()
                        .equals(utilisateur.getId())) {

            resp.sendError(
                    HttpServletResponse.SC_CONFLICT,
                    "Vous êtes déjà propriétaire de ce DVD."
            );

            return;
        }


        /*
         * THYMELEAF
         */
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
                "dvd",
                dvd
        );

        context.setVariable(
                "utilisateurConnecte",
                utilisateur
        );


        /*
         * Affichage de la page de confirmation
         */
        engine.process(
                "dvd-approprier",
                context,
                resp.getWriter()
        );
    }


    /*
     * ==========================================
     * POST
     * Effectue réellement l'appropriation
     * ==========================================
     */
    @Override
    protected void doPost(
            HttpServletRequest req,
            HttpServletResponse resp)
            throws IOException {

        req.setCharacterEncoding("UTF-8");


        /*
         * UTILISATEUR CONNECTÉ
         */
        Utilisateur utilisateur =
                getUtilisateurConnecte(req, resp);

        if (utilisateur == null) {
            return;
        }


        /*
         * ID DU DVD
         */
        Long id = lireId(req, resp);

        if (id == null) {
            return;
        }


        /*
         * RECHERCHE DU DVD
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
         * IMPORTANT :
         *
         * On vérifie ENCORE la disponibilité
         * dans le POST.
         *
         * Le DVD peut avoir été pris par
         * quelqu'un entre le GET et le POST.
         */

        // Protection contre une appropriation répétée.
        if (dvd.getEmprunteur() != null &&
                dvd.getEmprunteur().getId() != null &&
                utilisateur.getId() != null &&
                dvd.getEmprunteur()
                        .getId()
                        .equals(utilisateur.getId())) {

            resp.sendError(
                    HttpServletResponse.SC_CONFLICT,
                    "Vous avez déjà ce DVD en main."
            );

            return;
        }

        /*
         * Empêche également l'appropriation
         * de son propre DVD par requête POST
         * fabriquée manuellement.
         */
        if (dvd.getProprietaire() != null &&
                dvd.getProprietaire().getId() != null &&
                utilisateur.getId() != null &&
                dvd.getProprietaire()
                        .getId()
                        .equals(utilisateur.getId())) {

            resp.sendError(
                    HttpServletResponse.SC_CONFLICT,
                    "Vous êtes déjà propriétaire de ce DVD."
            );

            return;
        }


        /*
         * ==========================================
         * APPROPRIATION
         * ==========================================
         */

        dvd.setEmprunteur(
                utilisateur
        );


        /*
         * Dernière mise à jour
         */
        dvd.setDerniereMiseAJourLe(
                LocalDateTime.now()
        );

        dvd.setDerniereMiseAJourPar(
                utilisateur.getPrenom()
        );


        /*
         * Sauvegarde
         */
        dvdDao.update(dvd);


        /*
         * Retour vers le détail
         */
        resp.sendRedirect(
                req.getContextPath() +
                        "/dvd/detail?id=" +
                        dvd.getId()
        );
    }


    /*
     * ==========================================
     * UTILISATEUR CONNECTÉ
     * ==========================================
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


    /*
     * ==========================================
     * LECTURE DE L'ID
     * ==========================================
     */
    private Long lireId(
            HttpServletRequest req,
            HttpServletResponse resp)
            throws IOException {

        String idParam =
                req.getParameter("id");

        if (idParam == null ||
                idParam.isBlank()) {

            resp.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Identifiant du DVD manquant."
            );

            return null;
        }

        try {

            return Long.parseLong(
                    idParam.trim()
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