package com.example.ex4.mapper;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.ex4.dto.musica.MusicaResumeResponse;
import com.example.ex4.dto.playlist.PlaylistRequest;
import com.example.ex4.dto.playlist.PlaylistResponse;
import com.example.ex4.model.Playlist;

@Component
public class PlaylistMapper {

    public Playlist toEntity(PlaylistRequest dto) {
        return new Playlist(dto.nome());
    }

    public PlaylistResponse toResponse(Playlist playlist) {
        List<MusicaResumeResponse> musicas = playlist.getMusicas()
                .stream()
                .map(musica -> new MusicaResumeResponse(
                        musica.getId(),
                        musica.getNome(),
                        musica.getArtista()
                ))
                .toList();

        return new PlaylistResponse(
                playlist.getId(),
                playlist.getNome(),
                musicas
        );
    }
}