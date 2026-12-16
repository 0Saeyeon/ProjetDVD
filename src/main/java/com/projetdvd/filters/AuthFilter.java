package com.projetdvd.filters;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

import jakarta.servlet.annotation.WebFilter;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebFilter("/*")
public class AuthFilter implements Filter {

    @Override
    public void doFilter(
            ServletRequest request,
            ServletResponse response,
            FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req =
                (HttpServletRequest) request;

        HttpServletResponse resp =
                (HttpServletResponse) response;

        /*
         * ============================
         * Chemin demandé
         * ============================
         */

        String chemin = req.getServletPath();

        /*
         * ============================
         * Ressources publiques
         * ============================
         */

        boolean ressourceStatique =
                chemin.startsWith("/css/")
                        || chemin.startsWith("/js/")
                        || chemin.startsWith("/images/")
                        || chemin.startsWith("/favicon");

        if (ressourceStatique) {

            chain.doFilter(
                    request,
                    response
            );

            return;
        }

        /*
         * ============================
         * Page de connexion
         * ============================
         */

        if (chemin.equals("/login")) {

            chain.doFilter(
                    request,
                    response
            );

            return;
        }

        /*
         * ============================
         * Vérification de la session
         * ============================
         */

        HttpSession session =
                req.getSession(false);

        boolean connecte =
                session != null
                        && session.getAttribute(
                        "utilisateurConnecte"
                ) != null;

        /*
         * ============================
         * Utilisateur non connecté
         * ============================
         */

        if (!connecte) {

            resp.sendRedirect(
                    req.getContextPath()
                            + "/login"
            );

            return;
        }

        /*
         * ============================
         * Accès autorisé
         * ============================
         */

        chain.doFilter(
                request,
                response
        );
    }
}