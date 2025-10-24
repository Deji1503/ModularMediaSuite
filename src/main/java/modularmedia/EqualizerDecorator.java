/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modularmedia;

/**
 *
 * @author dejay
 */

public class EqualizerDecorator implements MediaComponent {
    private MediaComponent wrapped;

    public EqualizerDecorator(MediaComponent wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public void play() {
        wrapped.play();
        System.out.println("[Decorator] Equalizer applied: Bass +2dB, Treble +1dB");
    }
}

