package com.khadri.one.to.one.uni;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "parking_space")
public class ParkingSpace {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	private int slot;

	@Enumerated(EnumType.STRING)
	private Location location;
	
	// mappedBy says "The mapping is defined by the 'parkingSpace' field in Employee"
	@OneToOne(mappedBy = "parkingSpace")
	private Employee employee;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getSlot() {
		return slot;
	}

	public void setSlot(int slot) {
		this.slot = slot;
	}

	public Location getLocation() {
		return location;
	}

	public void setLocation(Location location) {
		this.location = location;
	}
	
	public void setEmployee(Employee employee) {
		this.employee = employee;
		employee.setParkingSpace(this);
	}

}
