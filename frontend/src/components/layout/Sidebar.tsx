import { NavLink } from "react-router-dom";
import {
    FaHome,
    FaUsers,
    FaCompactDisc,
    FaMusic,
    FaListUl
} from "react-icons/fa";

export default function Sidebar() {
    return (
        <div className="bg-dark text-white p-3" style={{ width: "260px" }}>

            <h3 className="mb-4">🎵 Music Manager</h3>

            <nav className="nav flex-column">

                <NavLink to="/" end className="nav-link text-white">
                    <FaHome className="me-2" />
                    Dashboard
                </NavLink>

                <NavLink to="/artists" className="nav-link text-white">
                    <FaUsers className="me-2" />
                    Artists
                </NavLink>

                <NavLink to="/albums" className="nav-link text-white">
                    <FaCompactDisc className="me-2" />
                    Albums
                </NavLink>

                <NavLink to="/songs" className="nav-link text-white">
                    <FaMusic className="me-2" />
                    Songs
                </NavLink>

                <NavLink to="/playlists" className="nav-link text-white">
                    <FaListUl className="me-2" />
                    Playlists
                </NavLink>

            </nav>

        </div>
    );
}