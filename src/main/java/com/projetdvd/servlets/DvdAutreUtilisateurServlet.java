package com.projetdvd.servlets;

import com.projetdvd.dao.DvdDao;
import com.projetdvd.dao.UserDao;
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
import java.util.List;

@WebServlet("/dvd/autre-utilisateur")
public class DvdAutreUtilisateurServlet extends HttpServlet {

    private final DvdDao dvdDao = new DvdDao();
    private final UserDao userDao = new UserDao();

    private static final int TAILLE_PAGE = 12;


    @Override
    protected void doGet(
            HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {


        /*
         * ==============================
         * UTILISATEUR CONNECTÉ
         * ==============================
         */

        HttpSession session =
                req.getSession(false);

        if (session == null ||
                session.getAttribute(
                        "utilisateurConnecte"
                ) == null) {

            resp.sendRedirect(
                    req.getContextPath() +
                            "/login"
            );

            return;
        }


        Utilisateur utilisateurConnecte =
                (Utilisateur)
                        session.getAttribute(
                                "utilisateurConnecte"
                        );


        /*
         * ==============================
         * LISTE DES AUTRES UTILISATEURS
         * ==============================
         */

        List<Utilisateur> utilisateurs =
                userDao.findAll()
                        .stream()
                        .filter(u ->
                                !u.getId().equals(
                                        utilisateurConnecte.getId()
                                )
                        )
                        .toList();


        /*
         * ==============================
         * PAGE
         * ==============================
         */

        int page = 1;

        String pageParam =
                req.getParameter("page");

        if (pageParam != null &&
                !pageParam.isBlank()) {

            try {

                page =
                        Integer.parseInt(
                                pageParam
                        );

                if (page < 1) {
                    page = 1;
                }

            } catch (NumberFormatException e) {

                page = 1;
            }
        }


        /*
         * ==============================
         * VALEURS PAR DÉFAUT
         * ==============================
         */

        Utilisateur utilisateurSelectionne =
                null;

        List<Dvd> dvds = null;

        long nombreTotal = 0;

        int totalPages = 0;


        /*
         * ==============================
         * UTILISATEUR SÉLECTIONNÉ
         * ==============================
         */

        String utilisateurIdParam =
                req.getParameter(
                        "utilisateurId"
                );


        if (utilisateurIdParam != null &&
                !utilisateurIdParam.isBlank()) {

            try {

                Long utilisateurId =
                        Long.parseLong(
                                utilisateurIdParam
                        );


                utilisateurSelectionne =
                        userDao.findById(
                                utilisateurId
                        );


                if (utilisateurSelectionne == null) {

                    resp.sendError(
                            HttpServletResponse.SC_NOT_FOUND,
                            "Utilisateur introuvable."
                    );

                    return;
                }


                /*
                 * On ne permet pas d'utiliser cette
                 * page pour sélectionner son propre
                 * compte.
                 */

                if (utilisateurSelectionne
                        .getId()
                        .equals(
                                utilisateurConnecte
                                        .getId()
                        )) {

                    resp.sendError(
                            HttpServletResponse.SC_BAD_REQUEST,
                            "Vous devez sélectionner un autre utilisateur."
                    );

                    return;
                }


                /*
                 * ==============================
                 * NOMBRE TOTAL DE DVD
                 * ==============================
                 */

                nombreTotal =
                        dvdDao.countEnMainParUtilisateur(
                                utilisateurSelectionne
                        );


                if (nombreTotal > 0) {

                    totalPages =
                            (int) Math.ceil(
                                    (double) nombreTotal /
                                            TAILLE_PAGE
                            );

                } else {

                    totalPages = 0;
                }


                /*
                 * Empêche ?page=999
                 */

                if (totalPages > 0 &&
                        page > totalPages) {

                    page = totalPages;
                }


                /*
                 * ==============================
                 * DVD DE LA PAGE
                 * ==============================
                 */

                dvds =
                        dvdDao.findEnMainParUtilisateurPage(
                                utilisateurSelectionne,
                                page,
                                TAILLE_PAGE
                        );


            } catch (NumberFormatException e) {

                resp.sendError(
                        HttpServletResponse.SC_BAD_REQUEST,
                        "Identifiant utilisateur invalide."
                );

                return;
            }
        }


        /*
         * ==============================
         * THYMELEAF
         * ==============================
         */

        TemplateEngine engine =
                (TemplateEngine)
                        getServletContext()
                                .getAttribute(
                                        "thymeleafEngine"
                                );


        if (engine == null) {

            throw new ServletException(
                    "Le moteur Thymeleaf n'est pas initialisé."
            );
        }


        resp.setContentType(
                "text/html;charset=UTF-8"
        );

        resp.setCharacterEncoding(
                "UTF-8"
        );


        Context context =
                new Context(
                        req.getLocale()
                );


        /*
         * ==============================
         * VARIABLES HTML
         * ==============================
         */

        context.setVariable(
                "utilisateurConnecte",
                utilisateurConnecte
        );

        context.setVariable(
                "utilisateurs",
                utilisateurs
        );

        context.setVariable(
                "utilisateurSelectionne",
                utilisateurSelectionne
        );

        context.setVariable(
                "dvds",
                dvds
        );

        context.setVariable(
                "page",
                page
        );

        context.setVariable(
                "totalPages",
                totalPages
        );

        context.setVariable(
                "nombreTotal",
                nombreTotal
        );

        context.setVariable(
                "taillePage",
                TAILLE_PAGE
        );

        context.setVariable(
                "pagePrecedente",
                page - 1
        );

        context.setVariable(
                "pageSuivante",
                page + 1
        );

        context.setVariable(
                "aPagePrecedente",
                page > 1
        );

        context.setVariable(
                "aPageSuivante",
                totalPages > 0 &&
                        page < totalPages
        );


        /*
         * ==============================
         * AFFICHAGE
         * ==============================
         */

        engine.process(
                "dvd-autre-utilisateur",
                context,
                resp.getWriter()
        );
    }
}