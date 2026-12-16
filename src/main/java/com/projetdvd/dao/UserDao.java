package com.projetdvd.dao;

import com.projetdvd.model.Utilisateur;
import com.projetdvd.util.JpaUtil;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class UserDao {

    /**
     * Ajoute un utilisateur.
     */
    public void save(Utilisateur utilisateur) {

        EntityManager em = JpaUtil.getEntityManager();

        try {
            em.getTransaction().begin();

            em.persist(utilisateur);

            em.getTransaction().commit();

        } catch (RuntimeException e) {

            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

            throw e;

        } finally {
            em.close();
        }
    }


    /**
     * Modifie un utilisateur existant.
     */
    public void update(Utilisateur utilisateur) {

        EntityManager em = JpaUtil.getEntityManager();

        try {
            em.getTransaction().begin();

            em.merge(utilisateur);

            em.getTransaction().commit();

        } catch (RuntimeException e) {

            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

            throw e;

        } finally {
            em.close();
        }
    }


    /**
     * Supprime un utilisateur.
     */
    public void delete(Long id) {

        EntityManager em = JpaUtil.getEntityManager();

        try {
            em.getTransaction().begin();

            Utilisateur utilisateur =
                    em.find(Utilisateur.class, id);

            if (utilisateur != null) {
                em.remove(utilisateur);
            }

            em.getTransaction().commit();

        } catch (RuntimeException e) {

            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

            throw e;

        } finally {
            em.close();
        }
    }


    /**
     * Recherche un utilisateur par son ID.
     */
    public Utilisateur findById(Long id) {

        EntityManager em = JpaUtil.getEntityManager();

        try {
            return em.find(
                    Utilisateur.class,
                    id
            );

        } finally {
            em.close();
        }
    }


    /**
     * Recherche un utilisateur par son courriel.
     */
    public Utilisateur findByCourriel(String courriel) {

        if (courriel == null || courriel.isBlank()) {
            return null;
        }

        EntityManager em = JpaUtil.getEntityManager();

        try {

            TypedQuery<Utilisateur> query =
                    em.createQuery(
                            "SELECT u " +
                                    "FROM Utilisateur u " +
                                    "WHERE LOWER(u.courriel) = LOWER(:courriel)",
                            Utilisateur.class
                    );

            query.setParameter(
                    "courriel",
                    courriel.trim()
            );

            try {
                return query.getSingleResult();

            } catch (NoResultException e) {
                return null;
            }

        } finally {
            em.close();
        }
    }


    /**
     * Retourne tous les utilisateurs
     * classés par prénom.
     */
    public List<Utilisateur> findAll() {

        EntityManager em = JpaUtil.getEntityManager();

        try {

            TypedQuery<Utilisateur> query =
                    em.createQuery(
                            "SELECT u " +
                                    "FROM Utilisateur u " +
                                    "ORDER BY u.prenom",
                            Utilisateur.class
                    );

            return query.getResultList();

        } finally {
            em.close();
        }
    }

    /**
     * Recherche un utilisateur par son prénom
     * ou son adresse courriel.
     */
    public Utilisateur findByIdentifiant(String identifiant) {

        if (identifiant == null || identifiant.isBlank()) {
            return null;
        }

        EntityManager em = JpaUtil.getEntityManager();

        try {

            TypedQuery<Utilisateur> query =
                    em.createQuery(
                            "SELECT u " +
                                    "FROM Utilisateur u " +
                                    "WHERE LOWER(u.prenom) = LOWER(:identifiant) " +
                                    "OR LOWER(u.courriel) = LOWER(:identifiant)",
                            Utilisateur.class
                    );

            query.setParameter(
                    "identifiant",
                    identifiant.trim()
            );

            /*
             * Évite une erreur si plusieurs utilisateurs
             * possèdent accidentellement le même prénom.
             */
            List<Utilisateur> resultats =
                    query.setMaxResults(1)
                            .getResultList();

            if (resultats.isEmpty()) {
                return null;
            }

            return resultats.get(0);

        } finally {

            em.close();
        }
    }
}