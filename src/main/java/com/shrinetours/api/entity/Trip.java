package com.shrinetours.api.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "trips")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Trip {
	@Id
	private String id;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id")
	private User user;
	private String city;
	private String imageUrl;
	private LocalDate startDate;
	private LocalDate endDate;
	private Integer placesCount;
	private Integer days;
	private Integer adults;
	private Integer kids;

	@PrePersist
	public void prePersist() {
		if (id == null)
			id = UUID.randomUUID().toString();
	}
}
