package sn.edu.isepat.ClientFeignGestionEtudiant;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
@Component
public class Demarrage implements CommandLineRunner {
    private final PatientRepository patientRepository;
    private final ClientGestionEtudiant clientGestionEtudiant;
    @Override
    public void run(String... args) throws Exception {
        log.info("Demarrage du serveur");
        log.info("recuperation de la liste des etudiants");
        List<Etudiant> etudiants = clientGestionEtudiant.getEtudiant();
        log.info("nombre d'etudiants {} ",etudiants.size());
        for (Etudiant etudiant : etudiants) {
            log.info("prenom : {}, nom {}, genre {}", etudiant.getPrenom(), etudiant.getNom(), etudiant.getGenre());
            Patient patient = Patient.builder()
                    .nom(etudiant.getNom())
                    .prenom(etudiant.getPrenom())
                    .email(etudiant.getEmail())
                    .fonction("Etudiant")
                    .idEtudiant(etudiant.getId())
                    .build();
            log.info("id etudiant {}",etudiant.getId());
            patientRepository.save(patient);
        }
    }

}
