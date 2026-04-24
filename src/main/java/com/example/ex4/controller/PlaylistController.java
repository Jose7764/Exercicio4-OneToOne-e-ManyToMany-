package com.example.ex4.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.ex4.dto.playlist.PlaylistAddMusicasRequest;
import com.example.ex4.dto.playlist.PlaylistRequest;
import com.example.ex4.dto.playlist.PlaylistResponse;
import com.example.ex4.service.PlaylistService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/playlist")
@RequiredArgsConstructor
public class PlaylistController {

    private final PlaylistService service;

    @PostMapping("/create")
    public ResponseEntity<PlaylistResponse> create(@RequestBody PlaylistRequest dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.create(dto));
    }

    @GetMapping("/listAll")
    public ResponseEntity<List<PlaylistResponse>> listAll() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(service.listAll());
    }

    @GetMapping("/list/{id}")
    public ResponseEntity<PlaylistResponse> listById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(service.listById(id));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<PlaylistResponse> update(@PathVariable Long id, @RequestBody PlaylistRequest dto) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(service.update(id, dto));
    }

    @PutMapping("/addMusicas/{playlistId}")
    public ResponseEntity<PlaylistResponse> addMusicas(
            @PathVariable Long playlistId,
            @RequestBody PlaylistAddMusicasRequest dto) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(service.addMusicas(playlistId, dto));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}