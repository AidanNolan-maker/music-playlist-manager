import type { BaseEntity } from "./BaseEntity";

export interface Album extends BaseEntity {
    title: string;
    artistId: number;
    artistName: string;
    releaseYear: number;
    genre: string;
    coverImageUrl: string;
}