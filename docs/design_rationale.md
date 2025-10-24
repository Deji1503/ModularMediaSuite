# Design Rationale

## Overview
The project refactors a simple media player into a modular streaming suite using design patterns to improve maintainability, flexibility, and scalability.

## Patterns Used

### Adapter Pattern
- **Classes**: LocalFileAdapter, StreamAdapter, ProxyMediaAdapter
- **Purpose**: Standardize access to multiple media sources, allowing the player to treat all sources uniformly.
- **Rationale**: Supports Open/Closed Principle; new sources can be added without changing player code.

### Strategy Pattern
- **Classes**: RendererStrategy, HardwareRenderer, SoftwareRenderer
- **Purpose**: Enable runtime switching between rendering modes.
- **Rationale**: Decouples rendering from playback logic for flexibility.

### Decorator Pattern
- **Classes**: SubtitleDecorator, EqualizerDecorator
- **Purpose**: Dynamically add features like subtitles or audio effects.
- **Rationale**: Extensibility without modifying the base player class.

### Composite Pattern
- **Class**: Playlist
- **Purpose**: Handle single media files and nested playlists uniformly.
- **Rationale**: Simplifies management of playlists and sub-playlists.

### Proxy Pattern
- **Class**: ProxyMediaAdapter
- **Purpose**: Add caching and control access to remote streams.
- **Rationale**: Improves performance and reduces network load.

## Principles Applied
- **Separation of Concerns**
- **Extensibility**
- **Reusability**
- **Maintainability**
- Follows **SOLID principles** and supports unit testing.

## Conclusion
The architecture demonstrates modularity, flexibility, and professional OOP practices, making it easy to extend or maintain while showcasing multiple design patterns effectively.
