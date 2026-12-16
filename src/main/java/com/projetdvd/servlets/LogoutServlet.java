package com.projetdvd.servlets;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

    @Override
    protected void doGet(
            HttpServletRequest req,
            HttpServletResponse resp)
            throws IOException {

        // Récupérer la session existante sans en créer une nouvelle
        HttpSession session = req.getSession(false);

        // Détruire complètement la session si elle existe
        if (session != null) {
            session.invalidate();
        }

        // Retour à la page de connexion
        resp.sendRedirect(
                req.getContextPath() + "/login"
        );
    }
}