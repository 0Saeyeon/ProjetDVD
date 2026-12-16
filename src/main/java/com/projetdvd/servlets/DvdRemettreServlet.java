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

import java.io.IOException;
import java.time.LocalDateTime;

@WebServlet("/dvd/remettre")
public class DvdRemettreServlet extends HttpServlet {

    private final DvdDao dvdDao = new DvdDao();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null ||
                session.getAttribute("utilisateurConnecte") == null) {

            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        Utilisateur utilisateur =
                (Utilisateur) session.getAttribute("utilisateurConnecte");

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

        // Sécurité : seul celui qui a le DVD peut le remettre
        if (dvd.getEmprunteur() == null ||
                !dvd.getEmprunteur().getId().equals(utilisateur.getId())) {

            resp.sendError(
                    HttpServletResponse.SC_FORBIDDEN,
                    "Vous n'avez pas actuellement ce DVD."
            );
            return;
        }

        dvd.setEmprunteur(null);

        dvd.setDerniereMiseAJourLe(LocalDateTime.now());
        dvd.setDerniereMiseAJourPar(utilisateur.getPrenom());

        dvdDao.update(dvd);

        resp.sendRedirect(
                req.getContextPath() + "/dvd/detail?id=" + dvd.getId()
        );
    }
}