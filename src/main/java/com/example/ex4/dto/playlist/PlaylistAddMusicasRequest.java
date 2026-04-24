package com.example.ex4.dto.playlist;

import java.util.List;

public record PlaylistAddMusicasRequest(
    List<Long> musicasIds
) {
}