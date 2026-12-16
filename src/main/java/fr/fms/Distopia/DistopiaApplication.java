package fr.fms.Distopia;

import fr.fms.Distopia.entities.Cinema;
import fr.fms.Distopia.entities.CinemaScreening;
import fr.fms.Distopia.entities.Film;
import fr.fms.Distopia.services.CinemaScreeningService;
import fr.fms.Distopia.services.CinemaService;
import fr.fms.Distopia.services.CityService;
import fr.fms.Distopia.services.FilmService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDateTime;


@SpringBootApplication
public class DistopiaApplication implements CommandLineRunner {

	CityService cityService;
	CinemaService cinemaService;
	FilmService filmService;
	CinemaScreeningService cinemaScreeningService;

	public DistopiaApplication(CinemaService cinemaService, CityService cityService, FilmService filmService, CinemaScreeningService cinemaScreeningService) {
		this.cinemaService = cinemaService;
		this.cityService = cityService;
		this.filmService = filmService;
		this.cinemaScreeningService = cinemaScreeningService;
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

/*		System.out.println("#######################");
		System.out.println("# TEST DE CinemaScreeningService #");
		System.out.println("#######################");

		cinemaScreeningService.getAllScreenings().forEach(System.out::println);
		CinemaScreening screening = cinemaScreeningService.getScreeningById(1L);
		System.out.println(screening);

		System.out.println("CREATION D'UNE NOUVELLE SEANCE");
		CinemaScreening newScreening = cinemaScreeningService.saveScreening(
				new CinemaScreening(LocalDateTime.now(), cinemaService.getCinemaById(1L), filmService.getFilmById(1L)));
		System.out.println(newScreening);

		System.out.println("MODIFICATION D'UNE SEANCE");
		newScreening.setCinema(cinemaService.getCinemaById(2L));
		cinemaScreeningService.saveScreening(newScreening);
		System.out.println(cinemaScreeningService.getScreeningById(newScreening.getId()));

		System.out.println("RECUPERATION DE TOUTES LES SEANCES D'UN FILM");
		cinemaScreeningService.getScreeningsByFilmId(1L).forEach(System.out::println);

		System.out.println("RECUPERATION DE TOUTES LES SEANCES D'UN CINEMA");
		cinemaScreeningService.getScreeningsByCinemaId(6L).forEach(System.out::println);

		System.out.println("RECUPERATION DE TOUTES LES SEANCES D'UN FILM DANS UN CINEMA");
		CinemaScreening newScreening2 = cinemaScreeningService.saveScreening(
				new CinemaScreening(
						LocalDateTime.of(2026, 12, 23, 14, 00),
						cinemaService.getCinemaById(1L),
						filmService.getFilmById(1L)));
		cinemaScreeningService.getScreeningsByCinemaIdAndFilmId(1L, 1L).forEach(System.out::println);

		System.out.println("SUPPRESSION D'UNE SEANCE");
		cinemaScreeningService.deleteScreening(newScreening.getId());
		cinemaScreeningService.deleteScreening(newScreening2.getId());*/

	}

}
