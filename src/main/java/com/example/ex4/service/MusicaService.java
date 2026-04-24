package com.example.ex4.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.ex4.dto.musica.MusicaRequest;
import com.example.ex4.dto.musica.MusicaResponse;
import com.example.ex4.mapper.MusicaMapper;
import com.example.ex4.model.Musica;
import com.example.ex4.repository.MusicaRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MusicaService {

    private final MusicaRepository repository;
    private final MusicaMapper mapper;

    public MusicaResponse create(MusicaRequest dto) {
        return mapper.toResponse(repository.save(mapper.toEntity(dto)));
    }

    public List<MusicaResponse> listAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public MusicaResponse listById(Long id) {
        Musica musica = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Música não encontrada com id: " + id));

        return mapper.toResponse(musica);
    }

    public MusicaResponse update(Long id, MusicaRequest dto) {
        Musica musica = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Música não encontrada com id: " + id));

        musica.setNome(dto.nome());
        musica.setArtista(dto.artista());

        return mapper.toResponse(repository.save(musica));
    }
}