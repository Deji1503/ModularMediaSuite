# Modular Media Streaming Suite

## Description
A modular and extensible media player built in Java demonstrating **Adapter, Strategy, Decorator, Composite, and Proxy patterns**. Supports:
- Local files and remote streams
- Dynamic feature plugins (subtitles, equalizer)
- Playlists and nested playlists
- Runtime renderer switching (hardware/software)
- Proxy caching of remote streams

## Setup
1. Open NetBeans.
2. Create a new Java project.
3. Copy the `src/modularmedia/` folder into the project source folder.
4. Copy the `docs/` folder for reference diagrams and documentation.

## How to Run
1. Run `App.java`.
2. Follow console prompts to:
   - Add media items to the playlist
   - Choose renderer (Software/Hardware)
   - Toggle decorators (subtitles/equalizer)
   - Add nested playlists
3. The playlist will play and display simulated outputs.

## Live Demo Features
- Playlist assembly
- Decorator toggling
- Renderer switching
- Remote cached stream simulation

## Documentation
See `docs/` folder for architecture overview, UML diagrams, design rationale, and reflection.
