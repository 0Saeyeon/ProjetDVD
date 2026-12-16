package com.projetdvd.servlets;

import com.projetdvd.dao.UserDao;
import com.projetdvd.model.Utilisateur;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import org.mindrot.jbcrypt.BCrypt;

import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private final UserDao userDao = new UserDao();

    /**
     * Affiche la page de connexion.
     */
    @Override
    protected void doGet(
            HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        /*
         * Si l'utilisateur est déjà connecté,
         * on l'envoie directement vers la liste.
         */
        HttpSession session = req.getSession(false);

        if (session != null
                && session.getAttribute("utilisateurConnecte") != null) {

            resp.sendRedirect(
                    req.getContextPath() + "/dvd/liste"
            );

            return;
        }

        afficherLogin(
                req,
                resp,
                null,
                null
        );
    }

    /**
     * Vérifie les informations de connexion.
     */
    @Override
    protected void doPost(
            HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        /*
         * ============================
         * Données du formulaire
         * ============================
         */

        String identifiant =
                req.getParameter("identifiant");

        String motDePasse =
                req.getParameter("motDePasse");

        /*
         * ============================
         * Validation
         * ============================
         */

        if (identifiant == null
                || identifiant.isBlank()
                || motDePasse == null
                || motDePasse.isBlank()) {

            afficherLogin(
                    req,
                    resp,
                    "Veuillez entrer votre prénom ou votre courriel et votre mot de passe.",
                    identifiant
            );

            return;
        }

        /*
         * ============================
         * Recherche de l'utilisateur
         * ============================
         */

        Utilisateur utilisateur =
                userDao.findByIdentifiant(
                        identifiant.trim()
                );

        /*
         * ============================
         * Vérification du mot de passe
         * ============================
         */

        boolean connexionValide = false;

        if (utilisateur != null
                && utilisateur.getMotDePasseHache() != null) {

            try {

                connexionValide =
                        BCrypt.checkpw(
                                motDePasse,
                                utilisateur.getMotDePasseHache()
                        );

            } catch (IllegalArgumentException e) {

                connexionValide = false;
            }
        }

        /*
         * ============================
         * Connexion refusée
         * ============================
         */

        if (!connexionValide) {

            afficherLogin(
                    req,
                    resp,
                    "Prénom, courriel ou mot de passe incorrect.",
                    identifiant
            );

            return;
        }

        /*
         * ============================
         * Connexion réussie
         * ============================
         */

        HttpSession session =
                req.getSession();

        session.setAttribute(
                "utilisateurConnecte",
                utilisateur
        );

        /*
         * ============================
         * Redirection
         * ============================
         */

        resp.sendRedirect(
                req.getContextPath()
                        + "/dvd/liste"
        );
    }

    /**
     * Affiche le template login.html.
     */
    private void afficherLogin(
            HttpServletRequest req,
            HttpServletResponse resp,
            String erreur,
            String identifiant)
            throws ServletException, IOException {

        resp.setContentType(
                "text/html;charset=UTF-8"
        );

        resp.setCharacterEncoding(
                "UTF-8"
        );

        /*
         * Récupération du moteur Thymeleaf
         */

        TemplateEngine engine =
                (TemplateEngine) getServletContext()
                        .getAttribute("thymeleafEngine");

        if (engine == null) {

            throw new ServletException(
                    "Le moteur Thymeleaf n'est pas configuré."
            );
        }

        /*
         * Création du contexte Thymeleaf
         */

        Context context =
                new Context(req.getLocale());

        /*
         * Variables disponibles
         * dans login.html
         */

        context.setVariable(
                "erreur",
                erreur
        );

        context.setVariable(
                "identifiant",
                identifiant
        );

        context.setVariable(
                "contextPath",
                req.getContextPath()
        );

        /*
         * Affichage de login.html
         */

        engine.process(
                "login",
                context,
                resp.getWriter()
        );
    }
}