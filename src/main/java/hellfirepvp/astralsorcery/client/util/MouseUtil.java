/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.client.util;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import net.minecraftforge.fml.util.ObfuscationReflectionHelper;
import org.lwjgl.glfw.GLFW;

import java.lang.reflect.Field;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: MouseUtil
 * Created by HellFirePvP
 * Date: 14.02.2020 / 21:52
 */
public class MouseUtil {

    // Cacheamos el campo para no perder rendimiento en el render loop
    private static final java.lang.reflect.Field MOUSE_GRABBED_FIELD =
            ObfuscationReflectionHelper.findField(MouseHandler.class, "mouseGrabbed");

    private static final Field IGNORE_FIRST_MOVE_FIELD =
            ObfuscationReflectionHelper.findField(MouseHandler.class, "ignoreFirstMove");


    private static boolean isMouseGrabbedInternal(MouseHandler handler) {
        try {
            return MOUSE_GRABBED_FIELD.getBoolean(handler);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    private static void setMouseGrabbedInternal(MouseHandler handler, boolean value) {
        try {
            MOUSE_GRABBED_FIELD.setBoolean(handler, value);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    private static void setIgnoreFirstMoveInternal(MouseHandler handler, boolean value) {
        try {
            IGNORE_FIRST_MOVE_FIELD.setBoolean(handler, value);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    public static void grab() {
        Minecraft mc = Minecraft.getInstance();
        MouseHandler handler = mc.mouseHandler;

        // Evaluamos usando nuestro helper de reflexión
        if (!isMouseGrabbedInternal(handler)) {

            // 1. Cambiamos el flag a true para congelar las llamadas de Minecraft
            setMouseGrabbedInternal(handler, true);

            // 2. Calculamos el centro de la ventana
            double xpos = (double)(mc.getWindow().getScreenWidth() / 2);
            double ypos = (double)(mc.getWindow().getScreenHeight() / 2);

            // 3. Bloqueamos el cursor de forma nativa (GLFW_CURSOR_DISABLED = 212995)
            InputConstants.grabOrReleaseMouse(mc.getWindow().getWindow(), GLFW.GLFW_CURSOR_DISABLED, xpos, ypos);

            // 4. Evitamos saltos bruscos de cámara al tomar el control
            setIgnoreFirstMoveInternal(handler, true);
        }
    }

    public static void ungrab() {
        Minecraft mc = Minecraft.getInstance();
        MouseHandler handler = mc.mouseHandler;

        if (isMouseGrabbedInternal(handler)) {
            // 1. Devolvemos el flag a false
            setMouseGrabbedInternal(handler, false);

            double xpos = (double)(mc.getWindow().getScreenWidth() / 2);
            double ypos = (double)(mc.getWindow().getScreenHeight() / 2);

            // 2. Liberamos el cursor (GLFW_CURSOR_NORMAL = 212994)
            InputConstants.grabOrReleaseMouse(mc.getWindow().getWindow(), GLFW.GLFW_CURSOR_NORMAL, xpos, ypos);
        }
    }
}