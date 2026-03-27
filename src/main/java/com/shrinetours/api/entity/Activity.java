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
public class Activity {
	@Id
	private String id;
	private String activityTime;
	private String title;
	private String duration;
	private BigDecimal cost;
	private String icon;

	@PrePersist
	public void prePersist() {
		if (id == null)
			id = UUID.randomUUID().toString();
	}
}
