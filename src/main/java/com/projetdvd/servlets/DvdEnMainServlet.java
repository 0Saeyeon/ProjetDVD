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
import java.util.List;

@WebServlet("/dvd/en-main")
public class DvdEnMainServlet extends HttpServlet {

    private final DvdDao dvdDao = new DvdDao();

    private static final int TAILLE_PAGE = 12;


    @Override
    protected void doGet(
            HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");


        /*
         * ============================
         * UTILISATEUR CONNECTÉ
         * ============================
         */

        HttpSession session =
                req.getSession(false);

        if (session == null ||
                session.getAttribute(
                        "utilisateurConnecte") == null) {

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
         * ============================
         * PAGE DEMANDÉE
         * ============================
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
         * ============================
         * NOMBRE TOTAL DE DVD
         * ============================
         */

        long nombreTotal =
                dvdDao.countByEmprunteur(
                        utilisateurConnecte
                );


        int totalPages =
                nombreTotal == 0
                        ? 0
                        : (int) Math.ceil(
                        (double) nombreTotal
                                / TAILLE_PAGE
                );


        /*
         * Si quelqu'un fabrique manuellement
         * une URL avec page=999.
         */

        if (totalPages > 0 &&
                page > totalPages) {

            page = totalPages;
        }


        /*
         * ============================
         * DVD DE LA PAGE
         * ============================
         */

        List<Dvd> dvds =
                dvdDao.findByEmprunteurPage(
                        utilisateurConnecte,
                        page,
                        TAILLE_PAGE
                );


        /*
         * ============================
         * THYMELEAF
         * ============================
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


        Context context =
                new Context(
                        req.getLocale()
                );


        context.setVariable(
                "dvds",
                dvds
        );

        context.setVariable(
                "utilisateurConnecte",
                utilisateurConnecte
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
                "aPagePrecedente",
                page > 1
        );

        context.setVariable(
                "aPageSuivante",
                page < totalPages
        );

        context.setVariable(
                "pagePrecedente",
                page - 1
        );

        context.setVariable(
                "pageSuivante",
                page + 1
        );


        engine.process(
                "dvd-en-main",
                context,
                resp.getWriter()
        );
    }
}