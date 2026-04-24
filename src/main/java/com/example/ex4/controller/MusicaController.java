package com.example.ex4.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.ex4.dto.musica.MusicaRequest;
import com.example.ex4.dto.musica.MusicaResponse;
import com.example.ex4.service.MusicaService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/musica")
@RequiredArgsConstructor
public class MusicaController {

    private final MusicaService service;

    @PostMapping("/create")
    public ResponseEntity<MusicaResponse> create(@RequestBody MusicaRequest dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.create(dto));
    }

    @GetMapping("/listAll")
    public ResponseEntity<List<MusicaResponse>> listAll() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(service.listAll());
    }

    @GetMapping("/list/{id}")
    public ResponseEntity<MusicaResponse> listById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(service.listById(id));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<MusicaResponse> update(@PathVariable Long id, @RequestBody MusicaRequest dto) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(service.update(id, dto));
    }
}