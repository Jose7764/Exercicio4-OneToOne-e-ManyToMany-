package com.example.ex4.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ex4.model.Musica;

public interface MusicaRepository extends JpaRepository<Musica, Long>{
    
}
