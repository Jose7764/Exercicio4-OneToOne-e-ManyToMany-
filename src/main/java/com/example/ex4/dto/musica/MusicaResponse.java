package com.example.ex4.dto.musica;

import java.util.List;

import com.example.ex4.dto.playlist.PlaylistResumeResponse;

public record MusicaResponse(
    Long id,
    String nome,
    String artista,
    List<PlaylistResumeResponse> playlists
) {
}