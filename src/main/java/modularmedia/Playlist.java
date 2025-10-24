/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modularmedia;

/**
 *
 * @author dejay
 */

import java.util.ArrayList;
import java.util.List;

public class Playlist implements MediaComponent {
    private String name;
    private List<MediaComponent> items = new ArrayList<>();

    public Playlist(String name) {
        this.name = name;
    }

    public void add(MediaComponent component) {
        items.add(component);
    }

    @Override
    public void play() {
        System.out.println("[Composite] Playlist: " + name);
        for (MediaComponent m : items) {
            m.play();
        }
    }
}
