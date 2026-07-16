import api from "../api/api";
import type { Artist, PageResponse } from "../types";
import type { ArtistRequest } from "../types/ArtistRequest";

export async function getArtists(
    search = "",
    page = 0,
    size = 10
): Promise<PageResponse<Artist>> {
    const response = await api.get<PageResponse<Artist>>(
        "/artists",
        {
            params: {
                name: search,
                page,
                size,
            },
        }
    );

    return response.data;
}

export async function getArtist(id: number): Promise<Artist> {
    const response = await api.get<Artist>(`/artists/${id}`);
    return response.data;
}

export async function createArtist(
    artist: ArtistRequest
) : Promise<Artist> {
    const response = await api.post<Artist>("/artists", artist);
    return response.data;
}

export async function updateArtist(
    id: number,
    artist: Omit<Artist, "id" | "createdAt" | "updatedAt">
): Promise<Artist> {
    const response = await api.put<Artist>(`/artists/${id}`, artist);
    return response.data;
}

export async function deleteArtist(id: number): Promise<void> {
    await api.delete(`/artists/${id}`);
}