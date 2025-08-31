package tubs.commandmenu;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.text.Text;

import java.util.ArrayList;

import static tubs.commandmenu.Constants.*;

public class CommandMenuScreen extends Screen {
    public CommandMenuScreen(Text title) {
        super(title);
    }

    @Override
    protected void init() {
        // get list from list manager
        ArrayList<Command> listOfCommands = CommandList.getCommandList();

        //create the edit button
        this.addDrawableChild(ButtonWidget.builder(Text.of("Edit Commands"), (btn) -> {
            MY_LOGGER.info("Launching the Edit Screen");
            MinecraftClient.getInstance().setScreen(
                    new EditCommandMenuScreen(Text.empty())
            );
        }).dimensions(BUTTON_LEFT_X + (BUTTONS_PER_ROW-1) * (COMMAND_BUTTON_WIDTH + WIDGET_SPACING), TITLE_Y -10, COMMAND_BUTTON_WIDTH, WIDGET_HEIGHT).build());
        //create the edit 2.0 button
        this.addDrawableChild(ButtonWidget.builder(Text.of("Edit Commands 2.0"), (btn) -> {
            MY_LOGGER.info("Launching the Edit 2.0 Screen");
            MinecraftClient.getInstance().setScreen(
                    new ScrollableEditCommandMenuScreen()
            );
        }).dimensions(BUTTON_LEFT_X + (BUTTONS_PER_ROW-2) * (COMMAND_BUTTON_WIDTH + WIDGET_SPACING), TITLE_Y -10, COMMAND_BUTTON_WIDTH, WIDGET_HEIGHT).build());

        // create a button for each command
        for (int i =0; i<listOfCommands.size(); i++) {
            Command currentCommand = listOfCommands.get(i);
            int buttonY = (i/BUTTONS_PER_ROW)*(WIDGET_HEIGHT + WIDGET_SPACING) + BOTTOM_OF_TITLE_Y;
            int columnNumber = i% BUTTONS_PER_ROW;
            int buttonX = BUTTON_LEFT_X + columnNumber *(COMMAND_BUTTON_WIDTH + WIDGET_SPACING);
            this.addDrawableChild(ButtonWidget.builder(Text.of(currentCommand.getButtonText()), (btn) -> {
                // When the button is clicked, we can execute the command in game
                ClientPlayerEntity player = MinecraftClient.getInstance().player;
                if (player == null) return;
                player.networkHandler.sendChatCommand(currentCommand.getCommand());
                assert this.client != null;
                this.client.setScreen(null);
            }).dimensions(buttonX, buttonY, COMMAND_BUTTON_WIDTH, WIDGET_HEIGHT).build());
        }
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        // Minecraft doesn't have a "label" widget, so we'll have to draw our own title text.
        // We'll subtract the font height from the Y position to make the text appear above the button.
        // Subtracting an extra 10 pixels will give the text some padding.
        // textRenderer, text, x, y, color, hasShadow
        context.drawText(this.textRenderer, "Command Menu", TITLE_X, TITLE_Y, 0xFFFFFFFF, true);
    }
}
