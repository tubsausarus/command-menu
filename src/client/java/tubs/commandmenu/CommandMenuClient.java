package tubs.commandmenu;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import static tubs.commandmenu.Constants.MY_LOGGER;

public class CommandMenuClient implements ClientModInitializer {
    public static KeyBinding openMenuKey;

    @Override
    public void onInitializeClient() {
        MY_LOGGER.info("Hello from Tubs Command Menu Mod!");
        // Load command list at startup
        CommandList.load();

        openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.overlaymod.show_menu", // Translation key
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_G, // Default: G
                "category.menumod" // Category
        ));

        // global tick listener for hotkeys that should work OUTSIDE GUIs
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenuKey.wasPressed()) {
                MinecraftClient.getInstance().setScreen(
                        new CommandMenuScreen(Text.empty())
                );
            }
        });
    }
}