package dev.fullscreenfix;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import org.lwjgl.glfw.GLFW;

/**
 * Im Vollbild minimiert GLFW das Fenster automatisch (GLFW_AUTO_ICONIFY),
 * sobald es den Fokus verliert, z.B. wenn man mit der Maus auf einen
 * zweiten Monitor klickt. Diese Mod schaltet das ab.
 */
public class FullscreenFixClient implements ClientModInitializer {

    private long lastWindow = 0L;

    @Override
    public void onInitializeClient() {
        // Beim Start sofort setzen, falls der Kontext schon aktiv ist.
        apply();
        // Nach jedem Tick erneut prüfen: Beim Wechsel Fenster <-> Vollbild
        // (F11) kann sich das Fenster-Handle ändern.
        ClientTickEvents.END_CLIENT_TICK.register(client -> apply());
    }

    private void apply() {
        long window = GLFW.glfwGetCurrentContext();
        if (window == 0L || window == lastWindow) {
            return;
        }
        GLFW.glfwSetWindowAttrib(window, GLFW.GLFW_AUTO_ICONIFY, GLFW.GLFW_FALSE);
        lastWindow = window;
    }
}
