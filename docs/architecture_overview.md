# Architecture Overview

The Modular Media Streaming Suite is designed to be modular, extensible, and maintainable. The architecture separates media sources, rendering strategies, feature decorators, and playlist management into distinct components.

## Key Components

- **BaseMediaPlayer**: Core player class that handles media playback.
- **IMediaSource**: Interface for media sources (local files, remote streams, HLS).
- **RendererStrategy**: Allows switching between hardware and software renderers.
- **Decorators**: SubtitleDecorator, EqualizerDecorator, and other feature extensions.
- **Playlist**: Composite pattern to manage single items or nested playlists.
- **ProxyMediaAdapter**: Proxy for caching remote streams.

## Benefits

- **Flexibility**: New media sources or decorators can be added without modifying existing code.
- **Maintainability**: Clear separation of concerns reduces code complexity.
- **Scalability**: Supports multiple playlists, nested structures, and runtime feature toggling.
