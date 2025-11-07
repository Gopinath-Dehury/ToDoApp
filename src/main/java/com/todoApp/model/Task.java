package com.todoApp.model;



import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class Task {

	@Id
	private String name;
	private String duration;
	@ManyToOne(cascade = CascadeType.ALL)
	private Userr user;
}
