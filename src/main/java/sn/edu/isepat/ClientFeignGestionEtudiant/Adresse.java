package sn.edu.isepat.ClientFeignGestionEtudiant;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @Builder  @AllArgsConstructor @NoArgsConstructor

public class Adresse {
    private String rue;
    private String ville;
    private String pays;
}
