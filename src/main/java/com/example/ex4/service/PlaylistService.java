package com.example.ex4.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.ex4.dto.playlist.PlaylistAddMusicasRequest;
import com.example.ex4.dto.playlist.PlaylistRequest;
import com.example.ex4.dto.playlist.PlaylistResponse;
import com.example.ex4.mapper.PlaylistMapper;
import com.example.ex4.model.Musica;
import com.example.ex4.model.Playlist;
import com.example.ex4.repository.MusicaRepository;
import com.example.ex4.repository.PlaylistRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PlaylistService {

    private final PlaylistRepository repository;
    private final MusicaRepository musicaRepository;
    private final PlaylistMapper mapper;

    public PlaylistResponse create(PlaylistRequest dto) {
        return mapper.toResponse(repository.save(mapper.toEntity(dto)));
    }

    public List<PlaylistResponse> listAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public PlaylistResponse listById(Long id) {
        Playlist playlist = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Playlist não encontrada com id: " + id));

        return mapper.toResponse(playlist);
    }

    public PlaylistResponse update(Long id, PlaylistRequest dto) {
        Playlist playlist = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Playlist não encontrada com id: " + id));

        playlist.setNome(dto.nome());

        return mapper.toResponse(repository.save(playlist));
    }

    public PlaylistResponse addMusicas(Long playlistId, PlaylistAddMusicasRequest dto) {
        Playlist playlist = repository.findById(playlistId)
                .orElseThrow(() -> new RuntimeException("Playlist não encontrada com id: " + playlistId));

        for (Long musicaId : dto.musicasIds()) {
            Musica musica = musicaRepository.findById(musicaId)
                    .orElseThrow(() -> new RuntimeException("Música não encontrada com id: " + musicaId));

            boolean jaExiste = playlist.getMusicas()
                    .stream()
                    .anyMatch(m -> m.getId().equals(musicaId));

            if (!jaExiste) {
                playlist.getMusicas().add(musica);
                musica.getPlaylists().add(playlist);
            }
        }

        return mapper.toResponse(repository.save(playlist));
    }

    public void delete(Long id) {
        Playlist playlist = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Playlist não encontrada com id: " + id));

        for (Musica musica : playlist.getMusicas()) {
            musica.getPlaylists().remove(playlist);
        }

        playlist.getMusicas().clear();
        repository.save(playlist);
        repository.delete(playlist);
    }
}