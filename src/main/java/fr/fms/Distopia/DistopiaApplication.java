package fr.fms.Distopia;

import fr.fms.Distopia.dao.CinemaScreeningRepository;
import fr.fms.Distopia.entities.Cinema;
import fr.fms.Distopia.entities.Film;
import fr.fms.Distopia.services.CinemaService;
import fr.fms.Distopia.services.CityService;
import fr.fms.Distopia.services.FilmService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class DistopiaApplication implements CommandLineRunner {

	CityService cityService;
	CinemaService cinemaService;
	FilmService filmService;
	CinemaScreeningRepository cinemaScreeningRepository;

	public DistopiaApplication(CinemaService cinemaService, CityService cityService, FilmService filmService, CinemaScreeningRepository cinemaScreeningRepository) {
		this.cinemaService = cinemaService;
		this.cityService = cityService;
		this.filmService = filmService;
		this.cinemaScreeningRepository = cinemaScreeningRepository;
	}

	public static void main(String[] args) {
		SpringApplication.run(DistopiaApplication.class, args);
	}

	@Override
	public void run(String... args) {

/*		System.out.println("#######################");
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
		cityService.deleteCity(newCity.getId());*/

/*		System.out.println("#######################");
		System.out.println("# TEST DE CinemaService #");
		System.out.println("#######################");

		cinemaService.getAllCinemas().forEach(System.out::println);
		Cinema cinema = cinemaService.getCinemaById(1L);

		System.out.println("CREATION D'UN NOUVEAU CINEMA");
		Cinema newCinema = cinemaService.saveCinema(new Cinema("Cine_test", "test", cinema.getCity()));
		System.out.println(newCinema);

		System.out.println("MODIFICATION D'UN CINEMA");
		newCinema.setName("Cine_test2");
		cinemaService.saveCinema(newCinema);
		System.out.println(cinemaService.getCinemaById(newCinema.getId()));

		System.out.println("RECUPERATION DES CINEMAS DEPUIS L'ID DE LA VILLE");
		cinemaService.getCinemasByCityId(1L).forEach(System.out::println);

		System.out.println("RECHERCHE DES CINEMAS PAR MOT-CLE");
		cinemaService.searchCinemas("UGC").forEach(System.out::println);

		System.out.println("SUPPRESSION D'UNE CINEMA");
		cinemaService.deleteCinema(newCinema.getId());*/

/*		System.out.println("#######################");
		System.out.println("# TEST DE FilmService #");
		System.out.println("#######################");

		filmService.getAllFilms().forEach(System.out::println);
		Film film = filmService.getFilmById(1L);
		System.out.println(film);

		System.out.println("CREATION D'UN NOUVEAU FILM");
		Film newFilm = filmService.saveFilm(new Film("Film_test", "synopsis_test"));
		System.out.println(newFilm);

		System.out.println("MODIFICATION D'UN FILM");
		newFilm.setName("Film_test2");
		filmService.saveFilm(newFilm);
		System.out.println(filmService.getFilmById(newFilm.getId()));

		System.out.println("RECUPERATION DES FILMS D'UN CINEMA");
		filmService.getFilmsByCinemaId(6L).forEach(System.out::println);

		System.out.println("SUPPRESSION D'UNE FILM");
		filmService.deleteFilm(newFilm.getId());*/

	}

}
