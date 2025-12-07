package com.example.SBoot_Movie_Crud.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.Data;
import jakarta.persistence.Id; // ✅ Add this line


@Entity
@Data
public class Movie {
   
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long Id;
	private String name;
	private String ImageLink;
	private String Genre;
	private Integer Rating;
	private String Actor;
	
}
