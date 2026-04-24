package com.example.ex4.mapper;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.ex4.dto.musica.MusicaRequest;
import com.example.ex4.dto.musica.MusicaResponse;
import com.example.ex4.dto.playlist.PlaylistResumeResponse;
import com.example.ex4.model.Musica;

@Component
public class MusicaMapper {

    public Musica toEntity(MusicaRequest dto) {
        return new Musica(dto.nome(), dto.artista());
    }

    public MusicaResponse toResponse(Musica musica) {
        List<PlaylistResumeResponse> playlists = musica.getPlaylists()
                .stream()
                .map(playlist -> new PlaylistResumeResponse(
                        playlist.getId(),
                        playlist.getNome()
                ))
                .toList();

        return new MusicaResponse(
                musica.getId(),
                musica.getNome(),
                musica.getArtista(),
                playlists
        );
    }
}