package sn.edu.isepat.ClientFeignGestionEtudiant;


import lombok.*;
@Data
public class Etudiant {
// ici on prend le json du microservice et on se refere pour contruire des champs car
  //car on peut ne pas savoir qui a creer ce proser
    private Integer id;
    private String nom;
    private String prenom;
    private String email;
    private Integer promo;
    private  Boolean etranger;
    private String genre;
    private String telephone;
    private Adresse address;

}
