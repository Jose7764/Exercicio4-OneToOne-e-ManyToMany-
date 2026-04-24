package com.example.ex4.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ex4.model.Playlist;

public interface PlaylistRepository extends JpaRepository<Playlist, Long>{
    
}
