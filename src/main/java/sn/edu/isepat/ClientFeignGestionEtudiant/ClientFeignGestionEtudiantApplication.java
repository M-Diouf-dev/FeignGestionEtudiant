package sn.edu.isepat.ClientFeignGestionEtudiant;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
//c'est toujour a mettre si on a choisi openFeignClient comme dependamce
@EnableFeignClients
@SpringBootApplication
public class ClientFeignGestionEtudiantApplication {

	public static void main(String[] args) {
		SpringApplication.run(ClientFeignGestionEtudiantApplication.class, args);
	}

}
