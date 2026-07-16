import type { Artist } from "../../types";

interface ArtistTableProps {
    artists: Artist[];
    onEdit: (artist: Artist) => void;
    onDelete: (artist: Artist) => void;
}

export default function ArtistTable({
    artists,
    onEdit,
    onDelete
}: ArtistTableProps) {
    return (
        <table className="table table-striped table-hover">

            <thead>

                <tr>

                    <th>Name</th>
                    <th>Country</th>
                    <th>Debut Year</th>

                </tr>

            </thead>

            <tbody>

                {artists.map((artist) => (
                    <tr key={artist.id}>

                        <td>{artist.name}</td>

                        <td>{artist.country}</td>

                        <td>{artist.debutYear}</td>

                        <button className="btn btn-sm btn-outline-primary" onClick={() => onEdit(artist)}>Edit</button>

                        <button className="btn btn-sm btn-outline-danger ms-2" onClick={() => onDelete(artist)}>Delete</button>

                    </tr>
                ))}

            </tbody>

        </table>
    );
}