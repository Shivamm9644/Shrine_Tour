package com.shrinetours.api.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import lombok.*;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Place {
	@Id
	private String id;
	private String name;
	private String city;
	private String category;
	private String imageUrl;
	private String typicalDuration;
	private BigDecimal rating;
	private Integer reviewsCount;
	private boolean verified;

	@PrePersist
	public void prePersist() {
		if (id == null)
			id = UUID.randomUUID().toString();
	}
}
