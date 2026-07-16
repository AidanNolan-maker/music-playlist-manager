import type { BaseEntity } from "./BaseEntity";

export interface Artist extends BaseEntity {
    name: string;
    country: string;
    biography: string;
    debutYear: number;
}