package com.codegnan.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@Entity
public class Medicine {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;
	private String company;
	private Double price;
	private LocalDate expiryDate;
	

	public Medicine(String name, String company, Double price, LocalDate expiryDate) {
		super();
		this.name = name;
		this.company = company;
		this.price = price;
		this.expiryDate = expiryDate;
		
	}

}
