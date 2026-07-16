import PageLayout from "../../components/layout/PageLayout";
import PrimaryButton from "../../components/common/PrimaryButton";

export default function SongsPage() {
    return (
        <PageLayout 
            title="Songs"
            action={
                <PrimaryButton>
                    Add Song
                </PrimaryButton>
            }
        >

            <p>Song management coming soon.</p>

        </PageLayout>
    );
}