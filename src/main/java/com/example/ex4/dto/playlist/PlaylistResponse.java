package com.example.ex4.dto.playlist;

import java.util.List;

import com.example.ex4.dto.musica.MusicaResumeResponse;

public record PlaylistResponse(
    Long id,
    String nome,
    List<MusicaResumeResponse> musicas
) {
}