import AppModal from "./AppModal";

interface ConfirmDialogProps {
    show: boolean;
    title: string;
    message: string;
    confirmText?: string;
    onConfirm: () => void;
    onCancel: () => void;
}

export default function ConfirmDialog({
    show,
    title,
    message,
    confirmText = "Delete",
    onConfirm,
    onCancel,
}: ConfirmDialogProps) {
    return (
        <AppModal
            show={show}
            title={title}
            onClose={onCancel}
        >
            <p>{message}</p>

            <div className="d-flex justify-content-end gap-2 mt-4">
                <button
                    className="btn btn-secondary"
                    onClick={onCancel}
                >Cancel</button>

                <button
                    className="btn btn-danger"
                    onClick={onConfirm}
                >{confirmText}</button>

            </div>
        </AppModal>
    );
}