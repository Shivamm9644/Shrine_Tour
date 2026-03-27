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
public class ItineraryDay {
	@Id
	private String id;
	private Integer dayNumber;
	@OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
	@JoinColumn(name = "itinerary_day_id")
	@Builder.Default
	private List<Activity> activities = new ArrayList<>();

	@PrePersist
	public void prePersist() {
		if (id == null)
			id = UUID.randomUUID().toString();
	}
}
