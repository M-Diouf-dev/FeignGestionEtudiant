package sn.edu.isepat.ClientFeignGestionEtudiant;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("patients")
public class PatientController {
    private final PatientService patientService;
    @GetMapping("/{id}")
    public ResponseEntity<Object> getAllPatients(@PathVariable("id") Integer id){
        Optional<Object> res = patientService.getPatien(id);
        if(res.isPresent()){
            return new ResponseEntity<>(res.get(), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @GetMapping("/Lister")
    public List<?> lister(){
       return patientService.listerEtudiant();
    }
}
