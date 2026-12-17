-- ProjetDVD: fictional data, for local demonstration only.

-- Run after Hibernate creates both tables in projetdvd_demo.

-- No DROP, DELETE or UPDATE statements; existing nonempty data is left untouched.

SET NAMES utf8mb4;

USE projetdvd_demo;

START TRANSACTION;

SET @seed = ((SELECT COUNT(*) FROM utilisateur) = 0 AND (SELECT COUNT(*) FROM dvd) = 0);

SET @hash = '$2a$12$e7asdDXca8fGguk.ZbFSquzmg5vTM5nftloCXyVNHu6Qivwea4HW2';

INSERT INTO utilisateur (prenom,courriel,motDePasseHache,role,notifAjout,notifRetrait,notifAppropriation,nbDvdParPage)
SELECT 'Admin','admin@demo.test',@hash,'ADMIN',1,1,1,12 FROM DUAL WHERE @seed = 1;

INSERT INTO utilisateur (prenom,courriel,motDePasseHache,role,notifAjout,notifRetrait,notifAppropriation,nbDvdParPage)
SELECT 'Alex','alex@demo.test',@hash,'SUPERUTILISATEUR',1,1,1,12 FROM DUAL WHERE @seed = 1;

INSERT INTO utilisateur (prenom,courriel,motDePasseHache,role,notifAjout,notifRetrait,notifAppropriation,nbDvdParPage)
SELECT 'Emma','emma@demo.test',@hash,'UTILISATEUR',1,1,1,12 FROM DUAL WHERE @seed = 1;

SET @admin = (SELECT id FROM utilisateur WHERE courriel = 'admin@demo.test');

SET @alex = (SELECT id FROM utilisateur WHERE courriel = 'alex@demo.test');

SET @emma = (SELECT id FROM utilisateur WHERE courriel = 'emma@demo.test');

INSERT INTO dvd (titreFrancais, titreOriginal, anneeSortie, categorie, dureeMinutes, realisateur, acteursPrincipaux, resume, imagePochette, langue, sousTitres, format, nbDisques, dvdOriginal, versionEtendue, visibleATous, proprietaire_id, emprunteur_id, derniereMiseAJourLe, derniereMiseAJourPar)
SELECT 'Avatar', 'Avatar', 2009, 'SCIENCE_FICTION', 162, 'James Cameron', 'Sam Worthington, Zoe Saldaña', 'Un ancien marine découvre les paysages de Pandora.', '/ProjetDVD/images/posters/avatar.jpg', 'Français, Anglais', 'Français, Anglais', 'Blu-ray', 2, 1, 0, 1, @admin, NULL, NOW(), 'Demo' FROM DUAL WHERE @seed = 1;

INSERT INTO dvd (titreFrancais, titreOriginal, anneeSortie, categorie, dureeMinutes, realisateur, acteursPrincipaux, resume, imagePochette, langue, sousTitres, format, nbDisques, dvdOriginal, versionEtendue, visibleATous, proprietaire_id, emprunteur_id, derniereMiseAJourLe, derniereMiseAJourPar)
SELECT 'Black Panther', 'Black Panther', 2018, 'ACTION', 134, 'Ryan Coogler', 'Chadwick Boseman, Michael B. Jordan', 'Le roi du Wakanda doit défendre son royaume et son héritage.', '/ProjetDVD/images/posters/black-panther.jpg', 'Français, Anglais', 'Français, Anglais', 'Blu-ray', 1, 1, 0, 1, @alex, NULL, NOW(), 'Demo' FROM DUAL WHERE @seed = 1;

INSERT INTO dvd (titreFrancais, titreOriginal, anneeSortie, categorie, dureeMinutes, realisateur, acteursPrincipaux, resume, imagePochette, langue, sousTitres, format, nbDisques, dvdOriginal, versionEtendue, visibleATous, proprietaire_id, emprunteur_id, derniereMiseAJourLe, derniereMiseAJourPar)
SELECT 'Coco', 'Coco', 2017, 'FILM_D_ANIMATION', 105, 'Lee Unkrich', 'Anthony Gonzalez, Gael García Bernal', 'Un jeune musicien découvre les secrets de son histoire familiale.', '/ProjetDVD/images/posters/coco.jpg', 'Français, Anglais', 'Français, Anglais', 'Blu-ray', 1, 1, 0, 1, @admin, @emma, NOW(), 'Demo' FROM DUAL WHERE @seed = 1;

INSERT INTO dvd (titreFrancais, titreOriginal, anneeSortie, categorie, dureeMinutes, realisateur, acteursPrincipaux, resume, imagePochette, langue, sousTitres, format, nbDisques, dvdOriginal, versionEtendue, visibleATous, proprietaire_id, emprunteur_id, derniereMiseAJourLe, derniereMiseAJourPar)
SELECT 'Dune', 'Dune', 2021, 'SCIENCE_FICTION', 155, 'Denis Villeneuve', 'Timothée Chalamet, Rebecca Ferguson', 'Un jeune héritier découvre son destin sur une planète désertique.', '/ProjetDVD/images/posters/dune.jpg', 'Français, Anglais', 'Français, Anglais', 'Blu-ray', 1, 1, 0, 1, @emma, @alex, NOW(), 'Demo' FROM DUAL WHERE @seed = 1;

INSERT INTO dvd (titreFrancais, titreOriginal, anneeSortie, categorie, dureeMinutes, realisateur, acteursPrincipaux, resume, imagePochette, langue, sousTitres, format, nbDisques, dvdOriginal, versionEtendue, visibleATous, proprietaire_id, emprunteur_id, derniereMiseAJourLe, derniereMiseAJourPar)
SELECT 'Forrest Gump', 'Forrest Gump', 1994, 'DRAME', 142, 'Robert Zemeckis', 'Tom Hanks, Robin Wright', 'Un homme traverse plusieurs événements marquants de son époque.', '/ProjetDVD/images/posters/forrest-gump.jpg', 'Français, Anglais', 'Français, Anglais', 'DVD', 1, 1, 0, 1, @emma, NULL, NOW(), 'Demo' FROM DUAL WHERE @seed = 1;

INSERT INTO dvd (titreFrancais, titreOriginal, anneeSortie, categorie, dureeMinutes, realisateur, acteursPrincipaux, resume, imagePochette, langue, sousTitres, format, nbDisques, dvdOriginal, versionEtendue, visibleATous, proprietaire_id, emprunteur_id, derniereMiseAJourLe, derniereMiseAJourPar)
SELECT 'Gladiateur', 'Gladiator', 2000, 'ACTION', 155, 'Ridley Scott', 'Russell Crowe, Joaquin Phoenix', 'Un général romain devenu gladiateur cherche à obtenir justice.', '/ProjetDVD/images/posters/gladiator.jpg', 'Français, Anglais', 'Français, Anglais', 'Blu-ray', 1, 1, 0, 1, @admin, NULL, NOW(), 'Demo' FROM DUAL WHERE @seed = 1;

INSERT INTO dvd (titreFrancais, titreOriginal, anneeSortie, categorie, dureeMinutes, realisateur, acteursPrincipaux, resume, imagePochette, langue, sousTitres, format, nbDisques, dvdOriginal, versionEtendue, visibleATous, proprietaire_id, emprunteur_id, derniereMiseAJourLe, derniereMiseAJourPar)
SELECT 'Inception', 'Inception', 2010, 'SCIENCE_FICTION', 148, 'Christopher Nolan', 'Leonardo DiCaprio, Marion Cotillard', 'Un spécialiste des rêves reçoit une mission particulière.', '/ProjetDVD/images/posters/inception.jpg', 'Français, Anglais', 'Français, Anglais', 'Blu-ray', 1, 1, 0, 1, @admin, NULL, NOW(), 'Demo' FROM DUAL WHERE @seed = 1;

INSERT INTO dvd (titreFrancais, titreOriginal, anneeSortie, categorie, dureeMinutes, realisateur, acteursPrincipaux, resume, imagePochette, langue, sousTitres, format, nbDisques, dvdOriginal, versionEtendue, visibleATous, proprietaire_id, emprunteur_id, derniereMiseAJourLe, derniereMiseAJourPar)
SELECT 'Interstellar', 'Interstellar', 2014, 'SCIENCE_FICTION', 169, 'Christopher Nolan', 'Matthew McConaughey, Anne Hathaway', 'Des explorateurs traversent l’espace pour chercher une planète habitable.', '/ProjetDVD/images/posters/interstellar.jpg', 'Français, Anglais', 'Français, Anglais', 'Blu-ray', 1, 1, 0, 1, @admin, @alex, NOW(), 'Demo' FROM DUAL WHERE @seed = 1;

INSERT INTO dvd (titreFrancais, titreOriginal, anneeSortie, categorie, dureeMinutes, realisateur, acteursPrincipaux, resume, imagePochette, langue, sousTitres, format, nbDisques, dvdOriginal, versionEtendue, visibleATous, proprietaire_id, emprunteur_id, derniereMiseAJourLe, derniereMiseAJourPar)
SELECT 'Intouchables', 'Intouchables', 2011, 'COMEDIE_DRAMATIQUE', 112, 'Olivier Nakache, Eric Toledano', 'Omar Sy, François Cluzet', 'Une amitié inattendue se développe entre deux hommes très différents.', '/ProjetDVD/images/posters/intouchables.jpg', 'Français', 'Français, Anglais', 'DVD', 1, 1, 0, 1, @emma, NULL, NOW(), 'Demo' FROM DUAL WHERE @seed = 1;

INSERT INTO dvd (titreFrancais, titreOriginal, anneeSortie, categorie, dureeMinutes, realisateur, acteursPrincipaux, resume, imagePochette, langue, sousTitres, format, nbDisques, dvdOriginal, versionEtendue, visibleATous, proprietaire_id, emprunteur_id, derniereMiseAJourLe, derniereMiseAJourPar)
SELECT 'Jurassic Park', 'Jurassic Park', 1993, 'SCIENCE_FICTION', 127, 'Steven Spielberg', 'Sam Neill, Laura Dern, Jeff Goldblum', 'Des scientifiques visitent un parc peuplé de dinosaures.', '/ProjetDVD/images/posters/jurassic-park.jpg', 'Français, Anglais', 'Français, Anglais', 'DVD', 1, 1, 0, 1, @alex, NULL, NOW(), 'Demo' FROM DUAL WHERE @seed = 1;

INSERT INTO dvd (titreFrancais, titreOriginal, anneeSortie, categorie, dureeMinutes, realisateur, acteursPrincipaux, resume, imagePochette, langue, sousTitres, format, nbDisques, dvdOriginal, versionEtendue, visibleATous, proprietaire_id, emprunteur_id, derniereMiseAJourLe, derniereMiseAJourPar)
SELECT 'Le Chevalier noir', 'The Dark Knight', 2008, 'ACTION', 152, 'Christopher Nolan', 'Christian Bale, Heath Ledger', 'Un héros masqué affronte un criminel qui menace Gotham.', '/ProjetDVD/images/posters/dark-knight.jpg', 'Français, Anglais', 'Français, Anglais', 'Blu-ray', 1, 1, 0, 1, @admin, NULL, NOW(), 'Demo' FROM DUAL WHERE @seed = 1;

INSERT INTO dvd (titreFrancais, titreOriginal, anneeSortie, categorie, dureeMinutes, realisateur, acteursPrincipaux, resume, imagePochette, langue, sousTitres, format, nbDisques, dvdOriginal, versionEtendue, visibleATous, proprietaire_id, emprunteur_id, derniereMiseAJourLe, derniereMiseAJourPar)
SELECT 'Le Prestige', 'The Prestige', 2006, 'SUSPENSE', 130, 'Christopher Nolan', 'Hugh Jackman, Christian Bale', 'Deux illusionnistes développent une rivalité obsessionnelle.', '/ProjetDVD/images/posters/prestige.jpg', 'Français, Anglais', 'Français, Anglais', 'Blu-ray', 1, 1, 0, 1, @admin, NULL, NOW(), 'Demo' FROM DUAL WHERE @seed = 1;

INSERT INTO dvd (titreFrancais, titreOriginal, anneeSortie, categorie, dureeMinutes, realisateur, acteursPrincipaux, resume, imagePochette, langue, sousTitres, format, nbDisques, dvdOriginal, versionEtendue, visibleATous, proprietaire_id, emprunteur_id, derniereMiseAJourLe, derniereMiseAJourPar)
SELECT 'Le Roi Lion', 'The Lion King', 1994, 'FILM_D_ANIMATION', 88, 'Roger Allers, Rob Minkoff', 'Matthew Broderick, James Earl Jones', 'Un jeune lion doit retrouver sa place dans son royaume.', '/ProjetDVD/images/posters/lion-king.jpg', 'Français, Anglais', 'Français, Anglais', 'DVD', 1, 1, 0, 1, @admin, NULL, NOW(), 'Demo' FROM DUAL WHERE @seed = 1;

INSERT INTO dvd (titreFrancais, titreOriginal, anneeSortie, categorie, dureeMinutes, realisateur, acteursPrincipaux, resume, imagePochette, langue, sousTitres, format, nbDisques, dvdOriginal, versionEtendue, visibleATous, proprietaire_id, emprunteur_id, derniereMiseAJourLe, derniereMiseAJourPar)
SELECT 'Matrix', 'The Matrix', 1999, 'SCIENCE_FICTION', 136, 'Lana et Lilly Wachowski', 'Keanu Reeves, Laurence Fishburne', 'Un programmeur découvre que sa réalité est une simulation.', '/ProjetDVD/images/posters/matrix.jpg', 'Français, Anglais', 'Français, Anglais', 'Blu-ray', 1, 1, 0, 1, @admin, NULL, NOW(), 'Demo' FROM DUAL WHERE @seed = 1;

INSERT INTO dvd (titreFrancais, titreOriginal, anneeSortie, categorie, dureeMinutes, realisateur, acteursPrincipaux, resume, imagePochette, langue, sousTitres, format, nbDisques, dvdOriginal, versionEtendue, visibleATous, proprietaire_id, emprunteur_id, derniereMiseAJourLe, derniereMiseAJourPar)
SELECT 'Oppenheimer', 'Oppenheimer', 2023, 'BIOGRAPHIE', 180, 'Christopher Nolan', 'Cillian Murphy, Emily Blunt', 'Le parcours du physicien associé au projet Manhattan.', '/ProjetDVD/images/posters/oppenheimer.jpg', 'Français, Anglais', 'Français, Anglais', 'Blu-ray', 2, 1, 0, 1, @admin, NULL, NOW(), 'Demo' FROM DUAL WHERE @seed = 1;

INSERT INTO dvd (titreFrancais, titreOriginal, anneeSortie, categorie, dureeMinutes, realisateur, acteursPrincipaux, resume, imagePochette, langue, sousTitres, format, nbDisques, dvdOriginal, versionEtendue, visibleATous, proprietaire_id, emprunteur_id, derniereMiseAJourLe, derniereMiseAJourPar)
SELECT 'Ratatouille', 'Ratatouille', 2007, 'FILM_D_ANIMATION', 111, 'Brad Bird', 'Patton Oswalt, Lou Romano', 'Un rat passionné de cuisine rêve de devenir chef à Paris.', '/ProjetDVD/images/posters/ratatouille.jpg', 'Français, Anglais', 'Français, Anglais', 'DVD', 1, 1, 0, 1, @admin, NULL, NOW(), 'Demo' FROM DUAL WHERE @seed = 1;

INSERT INTO dvd (titreFrancais, titreOriginal, anneeSortie, categorie, dureeMinutes, realisateur, acteursPrincipaux, resume, imagePochette, langue, sousTitres, format, nbDisques, dvdOriginal, versionEtendue, visibleATous, proprietaire_id, emprunteur_id, derniereMiseAJourLe, derniereMiseAJourPar)
SELECT 'Retour vers le futur', 'Back to the Future', 1985, 'SCIENCE_FICTION', 116, 'Robert Zemeckis', 'Michael J. Fox, Christopher Lloyd', 'Un adolescent voyage accidentellement dans le passé.', '/ProjetDVD/images/posters/back-to-the-future.jpg', 'Français, Anglais', 'Français, Anglais', 'DVD', 1, 1, 0, 1, @admin, @alex, NOW(), 'Demo' FROM DUAL WHERE @seed = 1;

INSERT INTO dvd (titreFrancais, titreOriginal, anneeSortie, categorie, dureeMinutes, realisateur, acteursPrincipaux, resume, imagePochette, langue, sousTitres, format, nbDisques, dvdOriginal, versionEtendue, visibleATous, proprietaire_id, emprunteur_id, derniereMiseAJourLe, derniereMiseAJourPar)
SELECT 'Seul sur Mars', 'The Martian', 2015, 'SCIENCE_FICTION', 144, 'Ridley Scott', 'Matt Damon, Jessica Chastain', 'Un astronaute abandonné sur Mars tente de survivre.', '/ProjetDVD/images/posters/martian.jpg', 'Français, Anglais', 'Français, Anglais', 'Blu-ray', 1, 1, 0, 1, @admin, NULL, NOW(), 'Demo' FROM DUAL WHERE @seed = 1;

INSERT INTO dvd (titreFrancais, titreOriginal, anneeSortie, categorie, dureeMinutes, realisateur, acteursPrincipaux, resume, imagePochette, langue, sousTitres, format, nbDisques, dvdOriginal, versionEtendue, visibleATous, proprietaire_id, emprunteur_id, derniereMiseAJourLe, derniereMiseAJourPar)
SELECT 'Titanic', 'Titanic', 1997, 'DRAME_SENTIMENTAL', 194, 'James Cameron', 'Leonardo DiCaprio, Kate Winslet', 'Deux jeunes voyageurs vivent une histoire romantique à bord du Titanic.', '/ProjetDVD/images/posters/titanic.jpg', 'Français, Anglais', 'Français, Anglais', 'DVD', 2, 1, 0, 1, @alex, @emma, NOW(), 'Demo' FROM DUAL WHERE @seed = 1;

INSERT INTO dvd (titreFrancais, titreOriginal, anneeSortie, categorie, dureeMinutes, realisateur, acteursPrincipaux, resume, imagePochette, langue, sousTitres, format, nbDisques, dvdOriginal, versionEtendue, visibleATous, proprietaire_id, emprunteur_id, derniereMiseAJourLe, derniereMiseAJourPar)
SELECT 'Top Gun : Maverick', 'Top Gun: Maverick', 2022, 'ACTION', 130, 'Joseph Kosinski', 'Tom Cruise, Miles Teller', 'Un pilote expérimenté entraîne une nouvelle génération de pilotes.', '/ProjetDVD/images/posters/top-gun-maverick.jpg', 'Français, Anglais', 'Français, Anglais', 'Blu-ray', 1, 1, 0, 1, @alex, NULL, NOW(), 'Demo' FROM DUAL WHERE @seed = 1;

COMMIT;

SELECT CASE WHEN @seed = 1 THEN 'Demo data inserted' ELSE 'Database not empty: no changes made' END AS result;

SELECT COUNT(*) AS dvd_count FROM dvd;

SELECT COUNT(*) AS user_count FROM utilisateur;
