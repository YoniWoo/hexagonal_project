-- ============================
-- 1. CRÉATION DU GÉRANT
-- ============================

INSERT INTO gerants (nom, prenom, email, telephone)
VALUES ('Durand', 'Paul', 'paul.durand@bank.com', '0102030405');

-- ============================
-- 2. CRÉATION DE L'AGENCE
-- ============================

INSERT INTO agences (id, nom, adresse, code_postal, ville, telephone, date_creation, gerant_id)
VALUES ('A001', 'Agence Paris', '1 rue de la Paix', '75000', 'Paris', '0102030406', CURRENT_DATE, 1);

-- ============================
-- 3. CRÉATION DU CONSEILLER
-- ============================

INSERT INTO conseillers (nom, prenom, email, telephone, agence_id)
VALUES ('Martin', 'Alice', 'alice.martin@bank.com', '0607080910', 'A001');

-- ============================
-- 4. CRÉATION DES CLIENTS
-- ============================

INSERT INTO clients (nom, prenom, adresse, code_postal, ville, telephone, type_client, conseiller_id)
VALUES
    ('Dupont', 'Jean', '1 rue de Paris', '75000', 'Paris', '0102030405', 'PARTICULIER', 1),
    ('Bernard', 'Marie', '10 avenue Lyon', '69000', 'Lyon', '0607080910', 'PARTICULIER', 1);

-- ============================
-- 5. CRÉATION DES COMPTES
-- ============================

INSERT INTO comptes (numero, solde, date_ouverture, type_compte, client_id)
VALUES
    ('CPT-SRC-001', 500.00, CURRENT_DATE, 'COURANT', 1),
    ('CPT-DEST-001', 100.00, CURRENT_DATE, 'COURANT', 2);

