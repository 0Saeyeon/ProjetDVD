package com.projetdvd.servlets;

import com.projetdvd.dao.DvdDao;
import com.projetdvd.model.Dvd;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import com.projetdvd.model.Utilisateur;

import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/dvd/liste")
public class DvdListeServlet extends HttpServlet {

    private final DvdDao dvdDao = new DvdDao();

    /*
     * L'énoncé demande 12 DVD par page.
     */
    private static final int TAILLE_PAGE = 12;


    @Override
    protected void doGet(
            HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {


        resp.setCharacterEncoding("UTF-8");

        resp.setContentType(
                "text/html;charset=UTF-8"
        );

        /*
         * ==========================================
         * UTILISATEUR CONNECTÉ
         * ==========================================
         */

        HttpSession session = req.getSession(false);

        if (session == null ||
                session.getAttribute("utilisateurConnecte") == null) {

            resp.sendRedirect(
                    req.getContextPath() + "/login"
            );

            return;
        }

        Utilisateur utilisateurConnecte =
                (Utilisateur) session.getAttribute(
                        "utilisateurConnecte"
                );


        /*
         * ==========================================
         * RECHERCHE
         * ==========================================
         */

        String recherche =
                req.getParameter("q");


        if (recherche != null) {

            recherche = recherche.trim();

            if (recherche.isEmpty()) {
                recherche = null;
            }
        }


        /*
         * ==========================================
         * TRI
         * ==========================================
         */

        String tri =
                req.getParameter("tri");


        /*
         * Sécurisation du paramètre.
         *
         * On accepte uniquement les trois tris
         * prévus par l'application.
         */

        if (!"utilisateur".equals(tri) &&
                !"utilisateur-titre".equals(tri) &&
                !"titre".equals(tri)) {

            tri = "titre";
        }


        /*
         * ==========================================
         * PAGE
         * ==========================================
         */

        int page = 1;

        String pageParam =
                req.getParameter("page");


        if (pageParam != null &&
                !pageParam.isBlank()) {

            try {

                page =
                        Integer.parseInt(pageParam);

                if (page < 1) {
                    page = 1;
                }

            } catch (NumberFormatException e) {

                page = 1;
            }
        }


        /*
         * ==========================================
         * NOMBRE TOTAL DE DVD
         * ==========================================
         */

        long nombreTotal =
                dvdDao.count(recherche);


        /*
         * Nombre total de pages.
         */

        int totalPages;

        if (nombreTotal == 0) {

            totalPages = 0;

        } else {

            totalPages =
                    (int) Math.ceil(
                            (double) nombreTotal /
                                    TAILLE_PAGE
                    );
        }


        /*
         * Empêche par exemple :
         *
         * ?page=9999
         */

        if (totalPages > 0 &&
                page > totalPages) {

            page = totalPages;
        }


        /*
         * ==========================================
         * RÉCUPÉRATION DES DVD
         * ==========================================
         */

        List<Dvd> dvds =
                dvdDao.findPage(
                        recherche,
                        tri,
                        page,
                        TAILLE_PAGE
                );


        /*
         * ==========================================
         * THYMELEAF
         * ==========================================
         */

        TemplateEngine engine =
                (TemplateEngine)
                        getServletContext()
                                .getAttribute(
                                        "thymeleafEngine"
                                );


        if (engine == null) {

            throw new ServletException(
                    "Le moteur Thymeleaf n'est pas configuré."
            );
        }


        Context context =
                new Context(
                        req.getLocale()
                );


        /*
         * ==========================================
         * VARIABLES DU TEMPLATE
         * ==========================================
         */

        context.setVariable(
                "dvds",
                dvds
        );

        context.setVariable(
                "recherche",
                recherche
        );

        context.setVariable(
                "tri",
                tri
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
                "contextPath",
                req.getContextPath()
        );

        context.setVariable(
                "utilisateurConnecte",
                utilisateurConnecte
        );


        /*
         * Variables pratiques pour le HTML.
         */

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
         * ==========================================
         * AFFICHAGE
         * ==========================================
         */

        engine.process(
                "dvd-liste",
                context,
                resp.getWriter()
        );
    }
}