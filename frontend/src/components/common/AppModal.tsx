import { Modal } from "react-bootstrap";
import type { ReactNode } from "react";

interface AppModalProps {
    show: boolean;
    title: string;
    children: ReactNode;
    onClose: () => void;
}

export default function AppModal({
    show,
    title,
    children,
    onClose,
}: AppModalProps) {
    return (
        <Modal
            show={show}
            onHide={onClose}
            centered
        >
            <Modal.Header closeButton>
                <Modal.Title>
                    {title}
                </Modal.Title>
            </Modal.Header>

            <Modal.Body>
                {children}
            </Modal.Body>

        </Modal>
    );
}