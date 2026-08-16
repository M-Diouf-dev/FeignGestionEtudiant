package sn.edu.isepat.ClientFeignGestionEtudiant;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "gestion-etudiant",url = "http://localhost:8080/")
public interface ClientGestionEtudiant {
@GetMapping("/etudiants")
    public List<Etudiant> getEtudiant();
@GetMapping("etudiants/{id}")
    public  Etudiant getEtudiant(@PathVariable("id") Integer id);
}
