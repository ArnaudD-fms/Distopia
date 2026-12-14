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
        City bordeaux = cityRepository.save(new City("Bordeaux", "33"));
		Cinema ugc = cinemaRepository.save(new Cinema("UGC Ciné Cité Bassins à Flot", "6 Quai Virginie Hériot", bordeaux));
		Cinema cgr = cinemaRepository.save(new Cinema("CGR Le Français", "9 Rue Montesquieu", bordeaux));
		Cinema megarama = cinemaRepository.save(new Cinema("Megarama Bordeaux", "7 Quai des Queyries", bordeaux));

		City Lyon = cityRepository.save(new City("Lyon", "69"));
		Cinema pathe = cinemaRepository.save(new Cinema("Pathé Bellecour", "79 Rue de la République", Lyon));
		Cinema ugc2 = cinemaRepository.save(new Cinema("UGC Ciné Cité Internationale", "80 Quai Charles de Gaulle", Lyon));

		City nantes = cityRepository.save(new City("Nantes", "44"));
		Cinema pathe2 = cinemaRepository.save(new Cinema("Pathé Nantes", "12 Pl. du Commerce", nantes));
		Cinema pathe3 = cinemaRepository.save(new Cinema("Pathé Atlantis", "8 All. la Pérouse", nantes));
		Cinema katorza = cinemaRepository.save(new Cinema("Katorza", "3 Rue Corneille", nantes));

		City toulouse = cityRepository.save(new City("Toulouse", "31"));
		Cinema pathe4 = cinemaRepository.save(new Cinema("Pathé Wilson", "3 Pl. du Président Thomas Wilson", toulouse));
		Cinema americanCosmograph = cinemaRepository.save(new Cinema("American Cosmograph", "24 Rue Montardy", toulouse));

		City montpellier = cityRepository.save(new City("Montpellier", "34"));
		Cinema cgr2 = cinemaRepository.save(new Cinema("CGR Montepllier Lattes", "ZAC des Commandeurs, rue Louis Lumière, 34970 Lattes", montpellier));
		Cinema megarama2 = cinemaRepository.save(new Cinema("Megarama Montepllier", "Zac des Verriès, 335 Rue de la Tour, 34980 Saint-Gely-Du-Fesc", montpellier));

		cinemaRepository.findByCityId(3L).forEach(System.out::println);
		cinemaRepository.findByNameContainingIgnoreCase("CGR").forEach(System.out::println);
	}

}
