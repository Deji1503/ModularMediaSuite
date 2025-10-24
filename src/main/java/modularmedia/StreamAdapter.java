/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modularmedia;

/**
 *
 * @author dejay
 */

public class StreamAdapter implements IMediaSource {
    private String streamUrl;

    public StreamAdapter(String streamUrl) {
        this.streamUrl = streamUrl;
    }

    @Override
    public String getMediaName() {
        return "Stream from " + streamUrl;
    }

    @Override
    public void load() {
        System.out.println("[Adapter] Connecting to remote stream: " + streamUrl);
    }
}

