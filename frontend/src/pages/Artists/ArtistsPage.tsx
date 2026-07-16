import PageLayout from "../../components/layout/PageLayout";
import PrimaryButton from "../../components/common/PrimaryButton";
import SearchBar from "../../components/common/SearchBar";
import LoadingSpinner from "../../components/common/LoadingSpinner";
import ErrorMessage from "../../components/common/ErrorMessage";
import EmptyState from "../../components/common/EmptyState";
import Card from "../../components/common/Card";

import ArtistTable from "../../components/artists/ArtistTable";

import { useArtists } from "../../hooks/useArtists";
import AppModal from "../../components/common/AppModal";
import ArtistForm from "../../components/artists/ArtistForm";

import { useState } from "react";

import { createArtist, updateArtist, deleteArtist } from "../../services/artistService";

import { useQueryClient, useMutation } from "@tanstack/react-query";

import type { Artist } from "../../types";

import type { ArtistRequest } from "../../types/ArtistRequest";
import ConfirmDialog from "../../components/common/ConfirmDialog";

export default function ArtistsPage() {
    const queryClient = useQueryClient();

    const createArtistMutation = useMutation({
        mutationFn: createArtist,

        onSuccess: () => {
            queryClient.invalidateQueries({
                queryKey: ["artists"],
            });

            setShowCreateModal(false);
        },
    });

    const updateArtistMutation = useMutation({
        mutationFn: ({
            id,
            artist,
        }: {
            id: number;
            artist: ArtistRequest;
        }) => updateArtist(id, artist),

        onSuccess: () => {
            queryClient.invalidateQueries({
                queryKey: ["artists"],
            });
        },
    });

    const deleteArtistMutation = useMutation({
        mutationFn: deleteArtist,

        onSuccess: () => {
            queryClient.invalidateQueries({
                queryKey: ["artists"],
            });
        },
    });

    const {
        artists,
        loading,
        error,

        search,
        setSearch,
    } = useArtists();

    const [showCreateModal, setShowCreateModal] = useState(false);
    const [selectedArtist, setSelectedArtist] = useState<Artist | null>(null);
    const [showEditModal, setShowEditModal] = useState(false);
    const [artistToDelete, setArtistToDelete] = useState<Artist | null>(null);

    return (
        <>
            <PageLayout
                title="Artists"
                action={
                    <PrimaryButton
                        onClick={() => setShowCreateModal(true)}
                    >
                        Add Artist
                    </PrimaryButton>
                }
            >
                <SearchBar
                    value={search}
                    onChange={setSearch}
                    placeholder="Search artists..."
                />

                {loading && <LoadingSpinner />}

                {!loading && error && (
                    <ErrorMessage message={error} />
                )}

                {!loading && !error && artists && artists.length === 0 && (
                    <EmptyState message="No artists have been added yet." />
                )}

                {!loading && !error && artists && artists.length > 0 && (
                    <Card>
                        <ArtistTable
                            artists={artists}
                            onEdit={(artist) => {
                                setSelectedArtist(artist);
                                setShowEditModal(true);
                            }}
                            onDelete={(artist) => {
                                setArtistToDelete(artist);
                            }}
                        />
                    </Card>
                )}
            </PageLayout>

            <AppModal
                show={showCreateModal}
                title="Create Artist"
                onClose={() => setShowCreateModal(false)}
            >
                <ArtistForm
                    submitLabel="Create Artist"
                    onSubmit={(artist) => {
                        createArtistMutation.mutate(artist);
                    }}
                />
            </AppModal>

            <AppModal
                show={showEditModal}
                title="Edit Artist"
                onClose={() => {
                    setShowEditModal(false);
                    setSelectedArtist(null);
                }}
            >
                {selectedArtist && (
                    <ArtistForm
                        initialValues={{
                            name: selectedArtist.name,
                            country: selectedArtist.country,
                            biography: selectedArtist.biography,
                            debutYear: selectedArtist.debutYear,
                        }}
                        submitLabel="Save Changes"
                        onSubmit={async (artist) => {
                            if (!selectedArtist) {
                                return;
                            }

                            updateArtistMutation.mutate(
                                {
                                    id: selectedArtist.id,
                                    artist,
                                },
                                {
                                    onSuccess: () => {
                                        setShowEditModal(true);
                                        setSelectedArtist(null);
                                    },
                                }
                            );
                        }}
                    />
                )}
            </AppModal>

            <ConfirmDialog
                show={artistToDelete !== null}
                title="Delete Artist"
                message={
                    artistToDelete
                        ? `Are you sure you want to delete "${artistToDelete.name}"?`
                        : ""
                }
                onCancel={() => setArtistToDelete(null)}
                onConfirm={() => {
                    if (!artistToDelete) {
                        return;
                    }

                    deleteArtistMutation.mutate(artistToDelete.id, {
                        onSuccess: () => {
                            setArtistToDelete(null);
                        },
                    });
                }}
            />
        </>
    );
}