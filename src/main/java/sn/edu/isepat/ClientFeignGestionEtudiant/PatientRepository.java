package sn.edu.isepat.ClientFeignGestionEtudiant;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PatientRepository extends JpaRepository<Patient,Integer> {

}
