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

@WebServlet("/dvd/detail")
public class DvdDetailServlet extends HttpServlet {

    private final DvdDao dvdDao = new DvdDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String idParam = req.getParameter("id");

        if (idParam == null || idParam.isBlank()) {
            resp.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Identifiant du DVD manquant."
            );
            return;
        }

        Long id;

        try {
            id = Long.parseLong(idParam);
        } catch (NumberFormatException e) {
            resp.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Identifiant du DVD invalide."
            );
            return;
        }

        Dvd dvd = dvdDao.findById(id);

        if (dvd == null) {
            resp.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "DVD introuvable."
            );
            return;
        }

        TemplateEngine engine =
                (TemplateEngine) getServletContext()
                        .getAttribute("thymeleafEngine");

        if (engine == null) {
            throw new ServletException(
                    "Le moteur Thymeleaf n'est pas initialisé."
            );
        }

        resp.setContentType("text/html;charset=UTF-8");
        resp.setCharacterEncoding("UTF-8");

        Context context = new Context(req.getLocale());
        HttpSession session = req.getSession(false);

        Utilisateur utilisateurConnecte = null;

        if (session != null) {
            utilisateurConnecte =
                    (Utilisateur) session.getAttribute("utilisateurConnecte");
        }

        context.setVariable(
                "utilisateurConnecte",
                utilisateurConnecte
        );

        context.setVariable("dvd", dvd);

        engine.process(
                "dvd-detail",
                context,
                resp.getWriter()
        );
    }


}