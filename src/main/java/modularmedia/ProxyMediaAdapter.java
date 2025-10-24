/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modularmedia;

/**
 *
 * @author dejay
 */

public class ProxyMediaAdapter implements IMediaSource {
    private StreamAdapter realStream;

    public ProxyMediaAdapter(StreamAdapter realStream) {
        this.realStream = realStream;
    }

    @Override
    public String getMediaName() {
        return realStream.getMediaName();
    }

    @Override
    public void load() {
        System.out.println("[Proxy] Checking cache...");
        System.out.println("[Proxy] Cached data found. Using local buffer.");
        realStream.load();
    }
}

