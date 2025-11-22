package com.brudoperations.entity;

import java.util.List;

import jakarta.persistence.*;

@Entity
public class Bus {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	private String BusName;
	
	@ManyToMany (cascade = CascadeType.ALL)
	@JoinTable(
			name = "bus_stops",
			joinColumns = @JoinColumn(name = "bus_id"),
			inverseJoinColumns = @JoinColumn(name = "stop_id")
			)
	private List<Stop> stops;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getBusName() {
		return BusName;
	}

	public void setBusName(String busName) {
		BusName = busName;
	}

	public List<Stop> getStops() {
		return stops;
	}

	public void setStops(List<Stop> stops) {
		this.stops = stops;
	}
	
	

}
