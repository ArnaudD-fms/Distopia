package fr.fms.Distopia;

import fr.fms.Distopia.dao.CinemaRepository;
import fr.fms.Distopia.dao.CinemaScreeningRepository;
import fr.fms.Distopia.dao.CityRepository;
import fr.fms.Distopia.dao.FilmRepository;
import fr.fms.Distopia.entities.Cinema;
import fr.fms.Distopia.entities.CinemaScreening;
import fr.fms.Distopia.entities.City;
import fr.fms.Distopia.entities.Film;
import fr.fms.Distopia.services.CityService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDateTime;
import java.util.List;

@SpringBootApplication
public class DistopiaApplication implements CommandLineRunner {

	CityService cityService;
	CinemaRepository cinemaRepository;
	FilmRepository filmRepository;
	CinemaScreeningRepository cinemaScreeningRepository;

	public DistopiaApplication(CinemaRepository cinemaRepository, CityService cityService, FilmRepository filmRepository, CinemaScreeningRepository cinemaScreeningRepository) {
		this.cinemaRepository = cinemaRepository;
		this.cityService = cityService;
		this.filmRepository = filmRepository;
		this.cinemaScreeningRepository = cinemaScreeningRepository;
	}

	public static void main(String[] args) {
		SpringApplication.run(DistopiaApplication.class, args);
	}

	@Override
	public void run(String... args) {

		System.out.println("#######################");
		System.out.println("# TEST DE CityService #");
		System.out.println("#######################");

		cityService.gatAllCites().forEach(System.out::println);
		City city = cityService.getCityById(1L);

		System.out.println("CREATION D'UNE NOUVELLE VILLE");
		City newCity = cityService.saveCity(new City("Test", "test"));
		System.out.println(newCity);

		System.out.println("MODIFICATION D'UNE VILLE");
		newCity.setName("test2");
		cityService.saveCity(newCity);
		System.out.println(cityService.getCityById(newCity.getId()));

		System.out.println("SUPPRESSION D'UNE VILLE");
		cityService.deleteCity(newCity.getId());
	}

}
