import PageLayout from "../../components/layout/PageLayout";
import PrimaryButton from "../../components/common/PrimaryButton";

export default function PlaylistsPage() {
    return (
        <PageLayout 
            title="Playlists"
            action={
                <PrimaryButton>
                    Add Playlist
                </PrimaryButton>
            }
        >

            <p>Playlist management coming soon.</p>

        </PageLayout>
    );
}