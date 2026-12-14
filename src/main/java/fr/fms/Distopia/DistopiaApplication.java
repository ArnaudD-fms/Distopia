package fr.fms.Distopia;

import fr.fms.Distopia.dao.CinemaRepository;
import fr.fms.Distopia.dao.CityRepository;
import fr.fms.Distopia.entities.Cinema;
import fr.fms.Distopia.entities.City;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DistopiaApplication implements CommandLineRunner {

	CityRepository cityRepository;
	CinemaRepository cinemaRepository;

	public DistopiaApplication(CinemaRepository cinemaRepository, CityRepository cityRepository) {
		this.cinemaRepository = cinemaRepository;
		this.cityRepository = cityRepository;
	}

	public static void main(String[] args) {
		SpringApplication.run(DistopiaApplication.class, args);
	}

	@Override
	public void run(String... args) {
/*        City bordeaux = cityRepository.save(new City("Bordeaux", "33"));
		Cinema ugc = cinemaRepository.save(new Cinema("UGC", "6 Quai Virginie Hériot", bordeaux));*/
	}

}
