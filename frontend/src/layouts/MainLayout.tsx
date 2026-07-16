import { Outlet } from "react-router-dom";
import Sidebar from "../components/layout/Sidebar";
import TopNavbar from "../components/layout/TopNavbar";

export default function MainLayout() {
    return (
        <div className="d-flex vh-100">

            <Sidebar />

            <div className="flex-grow-1 d-flex flex-column">

                <TopNavbar />

                <main className="flex-grow-1 p-4 bg-light overflow-auto">
                    <Outlet />
                </main>

            </div>

        </div>
    );
}