import {
  BrowserRouter,
  Routes,
  Route,
} from "react-router-dom";

import MainLayout from "./layouts/MainLayout";

import DashboardPage from "./pages/Dashboard/DashboardPage";
import ArtistsPage from "./pages/Artists/ArtistsPage";
import AlbumsPage from "./pages/Albums/AlbumsPage";
import SongsPage from "./pages/Songs/SongsPage";
import PlaylistsPage from "./pages/Playlists/PlaylistsPage";

export default function App() {
  return (
    <BrowserRouter>
    
      <Routes>

        <Route path="/" element={<MainLayout />}>

          <Route index element={<DashboardPage />} />

          <Route path="artists" element={<ArtistsPage />} />

          <Route path="albums" element={<AlbumsPage />} />

          <Route path="songs" element={<SongsPage />} />

          <Route path="playlists" element={<PlaylistsPage />} />

        </Route>

      </Routes>

    </BrowserRouter>
  );
}