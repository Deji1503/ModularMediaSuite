/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modularmedia;

/**
 *
 * @author dejay
 */


public class SubtitleDecorator implements MediaComponent {
    private MediaComponent wrapped;
    private String language;

    public SubtitleDecorator(MediaComponent wrapped, String language) {
        this.wrapped = wrapped;
        this.language = language;
    }

    @Override
    public void play() {
        wrapped.play();
        System.out.println("[Decorator] Subtitles displayed in " + language);
    }
}

