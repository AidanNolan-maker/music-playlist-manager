import type { ButtonHTMLAttributes, ReactNode } from "react";

interface PrimaryButtonProps extends ButtonHTMLAttributes<HTMLButtonElement> {
    children: ReactNode;
}

export default function PrimaryButton({
    children,
    ...props
}: PrimaryButtonProps) {
    return (
        <button className="btn btn-primary" {...props}>

            {children}

        </button>
    );
}