# 🎵 Music Playlist Manager

A full-stack music library and playlist management application built with **Spring Boot**, **React**, **TypeScript**, and **H2 Database**.

This application allows users to manage artists, albums, songs, and playlists through a modern web interface backed by a RESTful API. The project demonstrates enterprise software architecture, clean separation of concerns, and modern frontend development practices.

---

## Features

### 🎤 Artist Management
- Create, update, delete, and search artists
- Store artist biographies, country of origin, and debut year
- Server-side pagination, sorting, and filtering

### 💿 Album Management
- Create and manage albums
- Associate albums with artists
- Store album genre, release year, and cover image URL
- Search and filter albums

### 🎵 Song Management
- Create and manage songs
- Associate songs with albums
- Track number support
- Favorite songs
- Song ratings
- Play count tracking
- Search, sorting, and pagination

### 📂 Playlist Management
- Create custom playlists
- Add and remove songs
- Reorder playlist contents
- Playlist statistics
- Favorite playlists

### 📊 Dashboard
- Overview of the music library
- Quick navigation
- Library statistics *(currently in development)*

---

# Technologies Used

## Backend

- Java 25
- Spring Boot
- Spring Data JPA
- Spring Validation
- Hibernate
- Maven
- H2 Database
- Lombok

## Frontend

- React
- TypeScript
- Vite
- React Router
- Axios
- Bootstrap
- React Bootstrap
- React Icons

---

# Architecture

The backend follows a layered architecture:

```
Controller
    ↓
Service
    ↓
Repository
    ↓
Database
```

Additional architectural patterns include:

- DTO Pattern
- Repository Pattern
- Mapper Pattern
- Specification Pattern
- Global Exception Handling
- BaseEntity with automatic auditing
- RESTful API design

---

# Project Structure

```
MusicPlaylistManager/
│
├── src/                     # Spring Boot backend
│
├── frontend/
│   ├── src/
│   │   ├── api/
│   │   ├── components/
│   │   ├── layouts/
│   │   ├── pages/
│   │   ├── services/
│   │   ├── styles/
│   │   ├── types/
│   │   └── utils/
│   └── package.json
│
└── pom.xml
```

---

# Database Model

```
Artist
   │
   ▼
Album
   │
   ▼
Song

Playlist
   │
   ▼
PlaylistSong
   ▲
   │
Song
```

---

# REST API

## Artists

```
GET    /api/artists
GET    /api/artists/{id}
POST   /api/artists
PUT    /api/artists/{id}
DELETE /api/artists/{id}
```

## Albums

```
GET    /api/albums
GET    /api/albums/{id}
POST   /api/albums
PUT    /api/albums/{id}
DELETE /api/albums/{id}
```

## Songs

```
GET    /api/songs
GET    /api/songs/{id}
POST   /api/songs
PUT    /api/songs/{id}
DELETE /api/songs/{id}
```

## Playlists

```
GET    /api/playlists
GET    /api/playlists/{id}
POST   /api/playlists
PUT    /api/playlists/{id}
DELETE /api/playlists/{id}
```

## Playlist Songs

```
GET    /api/playlists/{playlistId}/songs
POST   /api/playlists/{playlistId}/songs/{songId}
DELETE /api/playlists/{playlistId}/songs/{playlistSongId}
PUT    /api/playlists/{playlistId}/songs/{playlistSongId}/position
```

---

# Running the Project

## Backend

```bash
mvn spring-boot:run
```

The backend runs on:

```
http://localhost:8080
```

---

## Frontend

```bash
cd frontend
npm install
npm run dev
```

The frontend runs on:

```
http://localhost:5173
```

---

# Future Improvements

- User authentication
- User accounts
- Playlist sharing
- Drag-and-drop playlist editing
- Album cover uploads
- Music player integration
- Dashboard analytics
- Dark mode
- Docker support
- PostgreSQL deployment
- Cloud deployment

---

# Learning Objectives

This project demonstrates experience with:

- Full-stack web development
- REST API design
- Spring Boot
- React
- TypeScript
- Java Persistence API (JPA)
- Entity relationships
- DTOs and Mappers
- Pagination and filtering
- Modern frontend architecture
- Clean software design

---

# Author

**Aidan Nolan**

Bachelor of Science in Computer Science  
University of Central Missouri

GitHub:
https://github.com/AidanNolan-maker
