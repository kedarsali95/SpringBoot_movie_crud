package com.example.SBoot_Movie_Crud.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.SBoot_Movie_Crud.Entity.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long>{

}
