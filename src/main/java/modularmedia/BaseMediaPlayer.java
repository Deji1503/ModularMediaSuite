/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modularmedia;

/**
 *
 * @author dejay
 */


public class BaseMediaPlayer implements MediaComponent {
    private IMediaSource source;
    private RendererStrategy renderer;

    public BaseMediaPlayer(IMediaSource source, RendererStrategy renderer) {
        this.source = source;
        this.renderer = renderer;
    }

    public void setRenderer(RendererStrategy renderer) {
        this.renderer = renderer;
    }

    @Override
    public void play() {
        source.load();
        renderer.render(source.getMediaName());
        System.out.println("[Media] Playing: " + source.getMediaName());
    }
}
