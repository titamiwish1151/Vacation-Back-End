package com.example.travelapp.entities;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name = "excursions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = "cartItems")
public class Excursion {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "excursion_id")
	private Long id;

	@Column(name = "excursion_title")
	private String excursion_title;

	@Column(name = "excursion_price")
	private BigDecimal excursion_price;

	@Column(name = "image_url")
	private String image_URL;

	@Column(name = "create_date")
	private Date createDate;

	@Column(name = "last_update")
	private Date lastUpdate;

	@ManyToOne
	@JoinColumn(name = "vacation_id", nullable = false)
	private Vacation vacation;

	@ManyToMany(mappedBy = "excursions", fetch = FetchType.LAZY)
	@Builder.Default
	private List<CartItem> cartItems = new ArrayList<>();

}
