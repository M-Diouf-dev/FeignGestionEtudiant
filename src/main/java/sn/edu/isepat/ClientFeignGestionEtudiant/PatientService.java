package sn.edu.isepat.ClientFeignGestionEtudiant;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class PatientService {
    private final PatientRepository patientRepository;
    private final ClientGestionEtudiant clientGestionEtudiant;

    public Optional<Object> getPatien(Integer id) {
        Optional<Patient> patient = patientRepository.findById(id);
        if (patient.isPresent()) {
            try {
                Integer idEtudiant = patient.get().getIdEtudiant();

                Etudiant etudiant = clientGestionEtudiant.getEtudiant(idEtudiant);
                if (etudiant != null) {
                    return Optional.of(etudiant);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return Optional.of(patient.get());
        } else {
            return Optional.empty();
        }

    }
    public List<?> listerEtudiant() {

        List<Etudiant> etudiants = clientGestionEtudiant.getEtudiant();

        if (!etudiants.isEmpty()) {
            return etudiants;
        }

        return patientRepository.findAll();
    }
}
