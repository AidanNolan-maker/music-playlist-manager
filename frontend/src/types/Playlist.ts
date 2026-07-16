import type { BaseEntity } from "./BaseEntity";

export interface Playlist extends BaseEntity {
    name: string;
    description: string;
    favorite: boolean;
    songCount: number;
    totalDuration: number;
}