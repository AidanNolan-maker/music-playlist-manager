import { useState } from "react";
import { useQuery } from "@tanstack/react-query";

import { getArtists } from "../services/artistService";

export function useArtists() {
    const [search, setSearch] = useState("");

    const query = useQuery({
        queryKey: ["artists", search],
        queryFn: () => getArtists(search),
    });

    return {
        artists: query.data?.content ?? [],
        loading: query.isPending,
        error: query.error
            ? "Unable to load artists."
            : null,

        search,
        setSearch,

        refresh: query.refetch,
    };
}