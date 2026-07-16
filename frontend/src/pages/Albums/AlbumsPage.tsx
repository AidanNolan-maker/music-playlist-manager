import PageLayout from "../../components/layout/PageLayout";
import PrimaryButton from "../../components/common/PrimaryButton";

export default function AlbumsPage() {
    return (
        <PageLayout 
            title="Albums"
            action={
                <PrimaryButton>
                    Add Album
                </PrimaryButton>
            }
        >

            <p>Album management coming soon.</p>

        </PageLayout>
    );
}