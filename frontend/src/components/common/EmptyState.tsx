interface EmptyStateProps {
    message: string;
}

export default function EmptyState({
    message,
}: EmptyStateProps) {
    return (
        <div className="text-center text-secondary py-5">

            <h4>{message}</h4>

        </div>
    );
}