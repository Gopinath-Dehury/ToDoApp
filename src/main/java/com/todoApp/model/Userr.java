package com.todoApp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Userr {
	@Id
	private String username;
	private String password;

}
