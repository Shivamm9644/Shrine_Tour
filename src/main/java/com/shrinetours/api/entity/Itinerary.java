package com.shrinetours.api.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Itinerary {
	@Id
	private String id;
	@OneToOne(fetch = FetchType.LAZY, optional = false)
	private Trip trip;
	private String title;
	private String city;
	@OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
	@JoinColumn(name = "itinerary_id")
	@Builder.Default
	private List<ItineraryDay> days = new ArrayList<>();

	@PrePersist
	public void prePersist() {
		if (id == null)
			id = UUID.randomUUID().toString();
	}
}
