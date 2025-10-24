/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modularmedia;

/**
 *
 * @author dejay
 */

public class SoftwareRenderer implements RendererStrategy {
    @Override
    public void render(String mediaName) {
        System.out.println("[Strategy] Rendering via CPU (software mode): " + mediaName);
    }
}
