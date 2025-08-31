package tubs.commandmenu;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.text.Text;

import java.util.ArrayList;

import static tubs.commandmenu.Constants.MY_LOGGER;

public class CommandMenuScreen extends Screen {
    // formerly 40 - this.textRenderer.fontHeight - 10 OR 40 - 9 - 10
    private final int TITLE_Y = 21;


    public CommandMenuScreen(Text title) {
        super(title);
    }

    @Override
    protected void init() {
        int WIDGET_HEIGHT = 20;
        int WIDGET_SPACING = 10;
        int COMMAND_BUTTON_WIDTH = 120;
        int BUTTON_LEFT_X = 25;
        int BUTTONS_PER_ROW = 3;
        int TEXT_FIELD_WIDTH =120;
        int ADD_WIDGETS_Y = this.height -40;
        int TEXT_MAX_LENGTH = 128;

        // get list from list manager
        ArrayList<Command> listOfCommands = CommandList.getCommandList();

        //create the edit button
        this.addDrawableChild(ButtonWidget.builder(Text.of("Edit Commands"), (btn) -> {
            MY_LOGGER.info("Launching the Edit Screen");
//            CommandList.removeCommand("test", "test");
//            assert this.client != null;
//            this.init(this.client, this.width, this.height);
        }).dimensions(BUTTON_LEFT_X + (BUTTONS_PER_ROW-1) * (COMMAND_BUTTON_WIDTH + WIDGET_SPACING), TITLE_Y -10, COMMAND_BUTTON_WIDTH, WIDGET_HEIGHT).build());

        // create a button for each command
        for (int i =0; i<listOfCommands.size(); i++) {
            Command currentCommand = listOfCommands.get(i);
            int BOTTOM_OF_TITLE_Y = 40;
            int buttonY = (i/BUTTONS_PER_ROW)*(WIDGET_HEIGHT + WIDGET_SPACING) + BOTTOM_OF_TITLE_Y;
            int columnNumber = i% BUTTONS_PER_ROW;
            int buttonX = BUTTON_LEFT_X + columnNumber *(COMMAND_BUTTON_WIDTH + WIDGET_SPACING);
            this.addDrawableChild(ButtonWidget.builder(Text.of(currentCommand.getButtonText()), (btn) -> {
                // When the button is clicked, we can execute the command in game
                ClientPlayerEntity player = MinecraftClient.getInstance().player;
                if (player == null) return;
                player.networkHandler.sendChatCommand(currentCommand.getCommand());
            }).dimensions(buttonX, buttonY, COMMAND_BUTTON_WIDTH, WIDGET_HEIGHT).build());
        }

        //render the widgets for adding new commands

        TextFieldWidget addText = new TextFieldWithHint(
                this.textRenderer,
                BUTTON_LEFT_X, // x position
                ADD_WIDGETS_Y, // y position
                TEXT_FIELD_WIDTH, // width
                WIDGET_HEIGHT, // height
                "Enter button text" // Widget's hint text
        );

        // Configure the text field
        addText.setMaxLength(TEXT_MAX_LENGTH);
        addText.setText(""); // Start with an empty string

        TextFieldWidget addCommand = new TextFieldWithHint(
                this.textRenderer,
                BUTTON_LEFT_X+ WIDGET_SPACING + TEXT_FIELD_WIDTH, // x position since this is the second one
                ADD_WIDGETS_Y, // y position
                TEXT_FIELD_WIDTH, // width
                WIDGET_HEIGHT, // height
                "Enter the command" // Widget's hint text
        );

        // Configure the text field
        addCommand.setMaxLength(TEXT_MAX_LENGTH);
        addCommand.setText(""); // Start with an empty string

        // Add the text field widgets to the list of drawable and tickable children
        this.addDrawableChild(addText);
        this.addDrawableChild(addCommand);

        // creates a "New Command" button
        this.addDrawableChild(ButtonWidget.builder(Text.of("Create Command"), (btn) -> {
            MY_LOGGER.info("Attempting to create a command {} with button label {}",addCommand.getText(), addText.getText());
            CommandList.addCommand(addText.getText(), addCommand.getText());
            assert this.client != null;
            this.init(this.client, this.width, this.height);
        }).dimensions(BUTTON_LEFT_X + 2 * (WIDGET_SPACING + TEXT_FIELD_WIDTH), ADD_WIDGETS_Y, COMMAND_BUTTON_WIDTH, WIDGET_HEIGHT).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        int TITLE_X = 40;
        // Minecraft doesn't have a "label" widget, so we'll have to draw our own title text.
        // We'll subtract the font height from the Y position to make the text appear above the button.
        // Subtracting an extra 10 pixels will give the text some padding.
        // textRenderer, text, x, y, color, hasShadow
        context.drawText(this.textRenderer, "Command Menu", TITLE_X, TITLE_Y, 0xFFFFFFFF, true);
    }
}
