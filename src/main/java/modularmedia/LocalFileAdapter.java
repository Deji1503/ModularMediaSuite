/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modularmedia;

/**
 *
 * @author dejay
 */

public class LocalFileAdapter implements IMediaSource {
    private String filename;

    public LocalFileAdapter(String filename) {
        this.filename = filename;
    }

    @Override
    public String getMediaName() {
        return filename;
    }

    @Override
    public void load() {
        System.out.println("[Adapter] Loading local file: " + filename);
    }
}
