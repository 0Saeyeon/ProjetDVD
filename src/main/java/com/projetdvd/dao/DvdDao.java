package com.projetdvd.dao;

import com.projetdvd.model.Dvd;
import com.projetdvd.model.Utilisateur;
import com.projetdvd.util.JpaUtil;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class DvdDao {

    public void save(Dvd dvd) {

        EntityManager em = JpaUtil.getEntityManager();

        try {
            em.getTransaction().begin();
            em.persist(dvd);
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


    public void update(Dvd dvd) {

        EntityManager em = JpaUtil.getEntityManager();

        try {
            em.getTransaction().begin();
            em.merge(dvd);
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


    public void delete(Long id) {

        EntityManager em = JpaUtil.getEntityManager();

        try {
            em.getTransaction().begin();

            Dvd dvd = em.find(Dvd.class, id);

            if (dvd != null) {
                em.remove(dvd);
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


    public Dvd findById(Long id) {

        EntityManager em = JpaUtil.getEntityManager();

        try {
            return em.find(Dvd.class, id);

        } finally {
            em.close();
        }
    }


    public List<Dvd> findAll() {

        EntityManager em = JpaUtil.getEntityManager();

        try {
            return em.createQuery(
                    "SELECT d FROM Dvd d " +
                            "ORDER BY d.titreFrancais ASC",
                    Dvd.class
            ).getResultList();

        } finally {
            em.close();
        }
    }


    public List<Dvd> findByProprietaire(Utilisateur proprietaire) {

        EntityManager em = JpaUtil.getEntityManager();

        try {

            return em.createQuery(
                            "SELECT d FROM Dvd d " +
                                    "WHERE d.proprietaire = :prop " +
                                    "ORDER BY d.titreFrancais ASC",
                            Dvd.class
                    )
                    .setParameter("prop", proprietaire)
                    .getResultList();

        } finally {
            em.close();
        }
    }


    public List<Dvd> findEmpruntes(Utilisateur emprunteur) {

        EntityManager em = JpaUtil.getEntityManager();

        try {

            return em.createQuery(
                            "SELECT d FROM Dvd d " +
                                    "WHERE d.emprunteur = :emp " +
                                    "ORDER BY d.titreFrancais ASC",
                            Dvd.class
                    )
                    .setParameter("emp", emprunteur)
                    .getResultList();

        } finally {
            em.close();
        }
    }


    public List<Dvd> searchByTitre(String texte) {

        if (texte == null || texte.isBlank()) {
            return findAll();
        }

        EntityManager em = JpaUtil.getEntityManager();

        try {

            TypedQuery<Dvd> query = em.createQuery(
                    "SELECT d FROM Dvd d " +
                            "WHERE LOWER(d.titreFrancais) LIKE :txt " +
                            "OR LOWER(d.titreOriginal) LIKE :txt " +
                            "ORDER BY d.titreFrancais ASC",
                    Dvd.class
            );

            query.setParameter(
                    "txt",
                    "%" + texte.trim().toLowerCase() + "%"
            );

            return query.getResultList();

        } finally {
            em.close();
        }
    }


    public List<Dvd> findByEmprunteur(Utilisateur utilisateur) {

        EntityManager em = JpaUtil.getEntityManager();

        try {

            return em.createQuery(
                            "SELECT d FROM Dvd d " +
                                    "WHERE d.emprunteur.id = :utilisateurId " +
                                    "ORDER BY d.titreFrancais ASC",
                            Dvd.class
                    )
                    .setParameter(
                            "utilisateurId",
                            utilisateur.getId()
                    )
                    .getResultList();

        } finally {
            em.close();
        }
    }

    public List<Dvd> findByEmprunteurPage(
            Utilisateur utilisateur,
            int page,
            int taillePage) {

        EntityManager em = JpaUtil.getEntityManager();

        try {

            return em.createQuery(
                            "SELECT d FROM Dvd d " +
                                    "WHERE d.emprunteur.id = :utilisateurId " +
                                    "ORDER BY d.titreFrancais ASC",
                            Dvd.class
                    )
                    .setParameter(
                            "utilisateurId",
                            utilisateur.getId()
                    )
                    .setFirstResult(
                            (page - 1) * taillePage
                    )
                    .setMaxResults(
                            taillePage
                    )
                    .getResultList();

        } finally {
            em.close();
        }
    }


    public long countByEmprunteur(
            Utilisateur utilisateur) {

        EntityManager em = JpaUtil.getEntityManager();

        try {

            return em.createQuery(
                            "SELECT COUNT(d) FROM Dvd d " +
                                    "WHERE d.emprunteur.id = :utilisateurId",
                            Long.class
                    )
                    .setParameter(
                            "utilisateurId",
                            utilisateur.getId()
                    )
                    .getSingleResult();

        } finally {
            em.close();
        }
    }


    public List<Dvd> findEnMainParUtilisateur(
            Utilisateur utilisateur) {

        EntityManager em = JpaUtil.getEntityManager();

        try {

            return em.createQuery(
                            "SELECT d FROM Dvd d " +
                                    "WHERE d.emprunteur.id = :utilisateurId " +
                                    "ORDER BY d.titreFrancais ASC",
                            Dvd.class
                    )
                    .setParameter(
                            "utilisateurId",
                            utilisateur.getId()
                    )
                    .getResultList();

        } finally {
            em.close();
        }
    }


    /*
     * Vérifie si un titre français existe déjà.
     * Utilisé lors de l'AJOUT.
     */
    public boolean existeTitreFrancais(
            String titreFrancais) {

        if (titreFrancais == null ||
                titreFrancais.isBlank()) {

            return false;
        }

        EntityManager em = JpaUtil.getEntityManager();

        try {

            Long nombre = em.createQuery(
                            "SELECT COUNT(d) FROM Dvd d " +
                                    "WHERE LOWER(TRIM(d.titreFrancais)) = " +
                                    "LOWER(TRIM(:titre))",
                            Long.class
                    )
                    .setParameter(
                            "titre",
                            titreFrancais
                    )
                    .getSingleResult();

            return nombre > 0;

        } finally {
            em.close();
        }
    }


    /*
     * Vérifie si un AUTRE DVD possède déjà
     * le même titre français.
     *
     * Utilisé lors de la MODIFICATION.
     */
    public boolean existeTitreFrancaisPourAutreDvd(
            String titreFrancais,
            Long dvdId) {

        if (titreFrancais == null ||
                titreFrancais.isBlank() ||
                dvdId == null) {

            return false;
        }

        EntityManager em = JpaUtil.getEntityManager();

        try {

            Long nombre = em.createQuery(
                            "SELECT COUNT(d) FROM Dvd d " +
                                    "WHERE LOWER(TRIM(d.titreFrancais)) = " +
                                    "LOWER(TRIM(:titre)) " +
                                    "AND d.id <> :id",
                            Long.class
                    )
                    .setParameter(
                            "titre",
                            titreFrancais
                    )
                    .setParameter(
                            "id",
                            dvdId
                    )
                    .getSingleResult();

            return nombre > 0;

        } finally {
            em.close();
        }
    }
    public long count(String recherche) {

        EntityManager em = JpaUtil.getEntityManager();

        try {

            String jpql =
                    "SELECT COUNT(d) FROM Dvd d";

            boolean avecRecherche =
                    recherche != null &&
                            !recherche.trim().isEmpty();

            if (avecRecherche) {

                jpql +=
                        " WHERE LOWER(d.titreFrancais) LIKE :recherche " +
                                "OR LOWER(d.titreOriginal) LIKE :recherche";
            }

            TypedQuery<Long> query =
                    em.createQuery(
                            jpql,
                            Long.class
                    );

            if (avecRecherche) {

                query.setParameter(
                        "recherche",
                        "%" +
                                recherche.trim().toLowerCase() +
                                "%"
                );
            }

            return query.getSingleResult();

        } finally {

            em.close();
        }
    }

    public List<Dvd> findPage(
            String recherche,
            String tri,
            int page,
            int limite) {

        EntityManager em = JpaUtil.getEntityManager();

        try {

            StringBuilder jpql =
                    new StringBuilder(
                            "SELECT d FROM Dvd d"
                    );

            boolean avecRecherche =
                    recherche != null &&
                            !recherche.trim().isEmpty();


            /*
             * ============================
             * Recherche
             * ============================
             */

            if (avecRecherche) {

                jpql.append(
                        " WHERE (" +
                                "LOWER(d.titreFrancais) LIKE :recherche " +
                                "OR LOWER(d.titreOriginal) LIKE :recherche" +
                                ")"
                );
            }


            /*
             * ============================
             * Tri
             * ============================
             */

            if ("utilisateur".equals(tri)) {

                jpql.append(
                        " ORDER BY " +
                                "CASE WHEN d.emprunteur IS NULL THEN 1 ELSE 0 END, " +
                                "d.emprunteur.prenom ASC"
                );

            } else if ("utilisateur-titre".equals(tri)) {

                jpql.append(
                        " ORDER BY " +
                                "CASE WHEN d.emprunteur IS NULL THEN 1 ELSE 0 END, " +
                                "d.emprunteur.prenom ASC, " +
                                "d.titreFrancais ASC"
                );

            } else {

                jpql.append(
                        " ORDER BY d.titreFrancais ASC"
                );
            }


            TypedQuery<Dvd> query =
                    em.createQuery(
                            jpql.toString(),
                            Dvd.class
                    );


            /*
             * ============================
             * Recherche
             * ============================
             */

            if (avecRecherche) {

                query.setParameter(
                        "recherche",
                        "%" +
                                recherche.trim().toLowerCase() +
                                "%"
                );
            }


            /*
             * ============================
             * Pagination
             * ============================
             *
             * Page 1 -> offset 0
             * Page 2 -> offset 12
             * Page 3 -> offset 24
             */

            int pageSecurisee =
                    Math.max(page, 1);

            int limiteSecurisee =
                    Math.max(limite, 1);

            int offset =
                    (pageSecurisee - 1)
                            * limiteSecurisee;


            query.setFirstResult(
                    offset
            );

            query.setMaxResults(
                    limiteSecurisee
            );


            return query.getResultList();

        } finally {

            em.close();
        }
    }

    public List<Dvd> findEnMainParUtilisateurPage(
            Utilisateur utilisateur,
            int page,
            int taillePage) {

        EntityManager em = JpaUtil.getEntityManager();

        try {

            TypedQuery<Dvd> query = em.createQuery(
                    "SELECT d FROM Dvd d " +
                            "WHERE d.emprunteur.id = :utilisateurId " +
                            "ORDER BY d.titreFrancais ASC",
                    Dvd.class
            );

            query.setParameter(
                    "utilisateurId",
                    utilisateur.getId()
            );

            int pageSecurisee = Math.max(page, 1);
            int tailleSecurisee = Math.max(taillePage, 1);

            int offset =
                    (pageSecurisee - 1) * tailleSecurisee;

            query.setFirstResult(offset);
            query.setMaxResults(tailleSecurisee);

            return query.getResultList();

        } finally {

            em.close();
        }
    }


    public long countEnMainParUtilisateur(
            Utilisateur utilisateur) {

        EntityManager em = JpaUtil.getEntityManager();

        try {

            return em.createQuery(
                            "SELECT COUNT(d) FROM Dvd d " +
                                    "WHERE d.emprunteur.id = :utilisateurId",
                            Long.class
                    )
                    .setParameter(
                            "utilisateurId",
                            utilisateur.getId()
                    )
                    .getSingleResult();

        } finally {

            em.close();
        }
    }
}
