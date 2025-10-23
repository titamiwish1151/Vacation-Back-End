package com.example.travelapp.entities;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "vacations")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vacation {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "vacation_id")
	private Long id;

	@Column(name = "vacation_title")
	private String vacationTitle;

	@Column(name = "description")
	private String description;

	@Column(name = "travel_fare_price")
	private BigDecimal travelFarePrice;

	@Column(name = "image_url")
	private String imageURL;

	@Column(name = "create_date")
	private Date createDate;

	@Column(name = "last_update")
	private Date lastUpdate;

	@OneToMany(mappedBy = "vacation", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
	@Builder.Default
	private List<Excursion> excursions = new ArrayList<>();
}
