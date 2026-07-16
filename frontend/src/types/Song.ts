import type { BaseEntity } from "./BaseEntity";

export interface Song extends BaseEntity {
    title: string;
    duration: number;
    trackNumber: number;
    albumGenre: string;
    albumReleaseYear: number;
    rating: number;
    playCount: number;
    favorite: boolean;
    albumId: number;
    albumTitle: string;
    artistId: number;
    artistName: string;
}