package bottledpepsi.leaning.keybind;

import bottledpepsi.leaning.Leaning;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;

public class LeaningKeybind {
    public static final KeyMapping.Category CATEGORY = new KeyMapping.Category(
            Identifier.fromNamespaceAndPath(Leaning.MOD_ID, "leaning")
    );

    public static final KeyMapping leanLeftKey = KeyMappingHelper.registerKeyMapping(
            new KeyMapping(
                    "key.leaning.lean_left",
                    InputConstants.Type.KEYSYM,
                    GLFW.GLFW_KEY_Z,
                    CATEGORY
            ));

    public static final KeyMapping leanRightKey = KeyMappingHelper.registerKeyMapping(
            new KeyMapping(
                    "key.leaning.lean_right",
                    InputConstants.Type.KEYSYM,
                    GLFW.GLFW_KEY_X,
                    CATEGORY
            ));
}
