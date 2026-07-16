import { useState } from "react";
import type { ArtistRequest } from "../../types/ArtistRequest";

interface ArtistFormProps {
    initialValues?: ArtistRequest;

    onSubmit: (artist: ArtistRequest) => void;

    submitLabel: string;
}

export default function ArtistForm( {
    initialValues = {
        name: "",
        country: "",
        biography: "",
        debutYear: new Date().getFullYear(),
    },
    onSubmit,
    submitLabel,
}: ArtistFormProps) {
    const [form, setForm] = useState(initialValues);

    function update<K extends keyof typeof form>(
        key: K,
        value: typeof form[K]
    ) {
        setForm((previous) => ({
            ...previous,
            [key]: value,
        }));
    }

    function handleSubmit(
        event: React.FormEvent
    ) {
        event.preventDefault();

        onSubmit(form);
    }

    return (
        <form onSubmit={handleSubmit}>

            <div className="mb-3">

                <label className="form-label">Name</label>

                <input
                    className="form-control"
                    value={form.name}
                    onChange={(e) =>
                        update("name", e.target.value)
                    }
                />

            </div>

            <div className="mb-3">

                <label className="form-label">Country</label>

                <input
                    className="form-control"
                    value={form.country}
                    onChange={(e) =>
                        update("country", e.target.value)
                    }
                />

            </div>

            <div className="mb-3">

                <label className="form-label">Biography</label>

                <textarea
                    className="form-control"
                    rows={4}
                    value={form.biography}
                    onChange={(e) =>
                        update("biography", e.target.value)
                    }
                />

            </div>

            <div className="mb-3">

                <label className="form-label">Debut Year</label>

                <input
                    type="number"
                    className="form-control"
                    value={form.debutYear}
                    onChange={(e) =>
                        update(
                            "debutYear",
                            Number(e.target.value)
                        )
                    }
                />

            </div>

            <button
                className="btn btn-primary"
                type="submit"
            >
                {submitLabel}
            </button>

        </form>
    );
}