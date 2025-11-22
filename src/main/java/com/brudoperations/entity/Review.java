package com.brudoperations.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "reviews")
public class Review {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	private String hotelReviews;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getHotelReviews() {
		return hotelReviews;
	}

	public void setHotelReviews(String hotelReviews) {
		this.hotelReviews = hotelReviews;
	}
	
	

}
