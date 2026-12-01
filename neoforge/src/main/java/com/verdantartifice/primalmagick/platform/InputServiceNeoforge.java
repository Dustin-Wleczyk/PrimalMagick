package com.verdantartifice.primalmagick.platform;

import com.mojang.blaze3d.platform.InputConstants;
import com.verdantartifice.primalmagick.platform.services.IInputService;
import net.minecraft.client.KeyMapping;
import org.lwjgl.sdl.SDLMouse;

import java.nio.FloatBuffer;

/**
 * Neoforge implementation of the input service.
 *
 * @author Daedalus4096
 */
public class InputServiceNeoforge implements IInputService {
    @Override
    public boolean isKeyDown(KeyMapping keybind) {
        if (keybind.isUnbound()) {
            return false;
        } else {
            boolean isDown = switch (keybind.getKey().getType()) {
                case KEYBOARD -> InputConstants.isKeyDown(keybind.getKey().getValue());
                case MOUSE -> (SDLMouse.SDL_GetMouseState((FloatBuffer) null, null) & (1 << (keybind.getKey().getValue() - 1))) != 0;
            };
            return isDown && keybind.getKeyConflictContext().isActive() && keybind.getKeyModifier().isActive(keybind.getKeyConflictContext());
        }
    }

    @Override
    public InputConstants.Key getKey(KeyMapping keybind) {
        return keybind.getKey();
    }
}
