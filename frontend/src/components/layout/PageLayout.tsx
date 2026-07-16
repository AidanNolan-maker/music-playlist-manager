import type { ReactNode } from "react";

interface PageLayoutProps {
    title: string;
    children: ReactNode;
    action?: ReactNode;
}

export default function PageLayout({
    title,
    children,
    action,
}: PageLayoutProps) {
    return (
        <div className="container-fluid">

            <div className="d-flex justify-content-between align-items-center mb-4">

                <h1 className="display-6">{title}</h1>

                {action}

            </div>

            {children}

        </div>
    );
}