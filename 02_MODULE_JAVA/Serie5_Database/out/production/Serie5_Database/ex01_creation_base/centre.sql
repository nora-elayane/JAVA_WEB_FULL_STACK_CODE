DROP DATABASE IF EXISTS centre ;

CREATE DATABASE centre CHARACTER SET utf84 ;
USE centre ;

CREATE TABLE users (
id INT AUTO_INCREMENT PRIMARY KEY ,
 username VARCHAR(50) UNIQUE NOT NULL ,
 password VARCHAR(255) NOT NULL
) ;

CREATE TABLE accounts (
id INT PRIMARY KEY ,
owner VARCHAR(50) NOT NULL ,
balance DECIMAL(10,2)  Not NULL
);

CREATE TABLE filieres (
    id INT PRIMARY KEY ,
    nom VARCHAR(50)  NOT NULL ;
) ;

CREATE TABLE stagiaires (
    id INTT AUTO_INCREMENT PRIMARY KEY ,
    nom VARCHAR(50) NOT NULL ,
    note DOUBLE NOT NULL ,
    filiere_id INT NOT NULL ,
    FOREIGN KEY (filiere_id) REFERENCES filieres(id)
) ;

CREATE TABLE produits (
    id INT PRIMARY KEY ,
    nom VARCHAR(50) NOT NULL ,
    prix DOUBLE NOT NULL ,
    stock INT NOT NULL
) ;

CREATE TABLE commandes (
    id INT AUTO_INCREMENT PRIMARY KEY ,
    produit_id INT NOT NULL,
    quantite INT NOT NULL ,
    FOREIGN KEY (produit_id) REFERENCES produits(id)
) ;

INSERT INTO users (username , password) VALUES ('aya' , 'java2026') , ('omar' , 'sql123' ) ;
INSERT INTO accounts VALUES (1 , 'Aya' , 500) , (2 , 'Omar' , 300) ;
INSERT INTO filieres VALUES (1 , 'Java') , (2 , 'Mobile') , (3 , 'IA') ;
INSERT INTO stagiaires (nom , note , filiere_id) VALUES ('Sara' , 16  , 1) , ('Yassine' , 9 , 1) , ('Nabile' , 13 , 2) , ('Hiba' , 18 , 2) , ('Anas' , 11 , 1) ;
INSERT INTO produits VALUES (1 , 'Clavier' , 150 , 10) , (2 , 'Souris' , 80 , 3) ;