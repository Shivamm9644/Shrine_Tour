package com.shrinetours.api.config;

import com.shrinetours.api.entity.*;
import com.shrinetours.api.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {
	private final UserRepository userRepository;
	private final TripRepository tripRepository;
	private final PlaceRepository placeRepository;
	private final ItineraryRepository itineraryRepository;
	private final PasswordEncoder passwordEncoder;

	@Override
	@Transactional
	public void run(String... args) {
		if (userRepository.count() > 0)
			return;
		User user = userRepository.save(User.builder().name("John Doe").email("demo@shrinetours.com")
				.phone("+91 9876543210").password(passwordEncoder.encode("password123")).dob(LocalDate.of(1990, 1, 1))
				.level("Explorer").levelProgress(new Double("0.75")).tripsCompleted(5).premium(true).build());
		placeRepository.saveAll(List.of(
				Place.builder().name("Van Vihar").city("Bhopal").category("Nature").imageUrl(
						"https://images.unsplash.com/photo-1564507592333-c60657eea523?q=80&w=800&auto=format&fit=crop")
						.typicalDuration("Typically requires 3h").rating(new BigDecimal("4.8")).reviewsCount(47)
						.verified(true).build(),
				Place.builder().name("Sanchi Stupa").city("Bhopal").category("Historical").imageUrl(
						"https://images.unsplash.com/photo-1524499982521-1ffd58dd89ea?q=80&w=800&auto=format&fit=crop")
						.typicalDuration("Typically requires 2h").rating(new BigDecimal("4.7")).reviewsCount(110)
						.verified(true).build(),
				Place.builder().name("Bhojpur Temple").city("Bhopal").category("Religious").imageUrl(
						"https://images.unsplash.com/photo-1589308078059-be1415eab4c3?q=80&w=800&auto=format&fit=crop")
						.typicalDuration("Typically requires 1h").rating(new BigDecimal("4.5")).reviewsCount(66)
						.verified(true).build(),
				Place.builder().name("Upper Lake").city("Bhopal").category("Leisure").imageUrl(
						"https://images.unsplash.com/photo-1506744038136-46273834b3fb?q=80&w=800&auto=format&fit=crop")
						.typicalDuration("Typically requires 2h").rating(new BigDecimal("4.4")).reviewsCount(95)
						.verified(true).build(),
				Place.builder().name("Baga Beach").city("Goa").category("Beach").imageUrl(
						"https://images.unsplash.com/photo-1507525428034-b723cf961d3e?q=80&w=800&auto=format&fit=crop")
						.typicalDuration("Typically requires 4h").rating(new BigDecimal("4.7")).reviewsCount(501)
						.verified(true).build()));
		Trip trip = tripRepository.save(Trip.builder().user(user).city("Bhopal")
				.imageUrl(
						"https://images.unsplash.com/photo-1599661046289-e31897846e41?q=80&w=1200&auto=format&fit=crop")
				.startDate(LocalDate.of(2026, 4, 23)).endDate(LocalDate.of(2026, 4, 26)).placesCount(5).days(3)
				.adults(2).kids(1).build());
		itineraryRepository
				.save(Itinerary
						.builder().trip(
								trip)
						.title("Bhopal Spiritual & City Tour").city("Bhopal")
						.days(List.of(ItineraryDay.builder().dayNumber(1)
								.activities(List.of(Activity.builder().activityTime("10:00").title("Start from Hotel")
										.duration("30 min").cost(new BigDecimal("2500")).icon("car").build(),
										Activity.builder().activityTime("10:30").title("Enjoy the wild at Van Vihar")
												.duration("3 hr").cost(new BigDecimal("50")).icon("explore").build()))
								.build(),
								ItineraryDay.builder().dayNumber(2).activities(List.of(
										Activity.builder().activityTime("09:00").title("Visit Sanchi Stupa")
												.duration("2 hr").cost(new BigDecimal("100")).icon("temple").build(),
										Activity.builder().activityTime("13:00").title("Lunch at Lake View")
												.duration("1 hr").cost(new BigDecimal("800")).icon("restaurant")
												.build()))
										.build(),
								ItineraryDay.builder().dayNumber(3).activities(List.of(
										Activity.builder().activityTime("11:00").title("Bhojpur Temple Darshan")
												.duration("2 hr").cost(new BigDecimal("0")).icon("temple").build(),
										Activity.builder().activityTime("17:00").title("Evening at Upper Lake")
												.duration("1.5 hr").cost(new BigDecimal("0")).icon("water").build()))
										.build()))
						.build());
	}
}
