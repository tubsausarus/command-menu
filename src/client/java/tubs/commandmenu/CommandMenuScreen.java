package tubs.commandmenu;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.text.Text;

public class CommandMenuScreen extends Screen {
    // TODO: private list of commands not set so we can preserve the order? or yes set and have an order property? *thinking*
    private final Command townSpawn;
    private final Command warpYggdrisil;

    // yggdrasil
    // town
    // nation
    // outpost
    public CommandMenuScreen(Text title) {
        super(title);
        townSpawn = new Command("Warp to my home town", "t spawn");
        warpYggdrisil = new Command("Warp Yggdrisil", "warp yggdrasil");
    }

    @Override
    protected void init() {

        // The TextRenderer instance
        // x position (left middle left)
        // y position
        // width
        // height
        // Widget's message text
        TextFieldWidget addText = new TextFieldWithHint(
                this.textRenderer, // The TextRenderer instance
                this.width / 32, // x position (left middle left)
                this.height - 40, // y position
                150, // width
                20, // height
                "Enter button text here" // Widget's hint text
        );

        // Configure the text field
        addText.setMaxLength(128);
        addText.setText(""); // Start with an empty string

        // Add the widget to the list of drawable and tickable children
        this.addDrawableChild(addText);

        // The TextRenderer instance
        // x position (center)
        // y position
        // width
        // height
        // Widget's message text
        TextFieldWidget addCommand = new TextFieldWithHint(
                this.textRenderer, // The TextRenderer instance
                this.width / 3, // x position (center)
                this.height - 40, // y position
                150, // width
                20, // height
                "Enter the command here (without the slash)" // Widget's hint text
        );

        // Configure the text field
        addCommand.setMaxLength(128);
        addCommand.setText(""); // Start with an empty string

        // Add the widget to the list of drawable and tickable children
        this.addDrawableChild(addCommand);

        ButtonWidget yggdrasilWidget = ButtonWidget.builder(Text.of(warpYggdrisil.getButtonText()), (btn) -> {
            // When the button is clicked, we can execute a command in game
            ClientPlayerEntity player = MinecraftClient.getInstance().player;
            if(player == null) return;
            player.networkHandler.sendChatCommand(warpYggdrisil.getCommand());
        }).dimensions(170, 40, 120, 20).build();

        ButtonWidget townSpawnWidget = ButtonWidget.builder(Text.of(townSpawn.getButtonText()), (btn) -> {
            // When the button is clicked, we can execute a command in game
            ClientPlayerEntity player = MinecraftClient.getInstance().player;
            if(player == null) return;
            player.networkHandler.sendChatCommand(townSpawn.getCommand());
        }).dimensions(170, 40, 120, 20).build();

        this.addDrawableChild(townSpawnWidget);
        this.addDrawableChild(yggdrasilWidget);

    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);

        // Minecraft doesn't have a "label" widget, so we'll have to draw our own title text.
        // We'll subtract the font height from the Y position to make the text appear above the button.
        // Subtracting an extra 10 pixels will give the text some padding.
        // textRenderer, text, x, y, color, hasShadow
        context.drawText(this.textRenderer, "Command Menu", 40, 40 - this.textRenderer.fontHeight - 10, 0xFFFFFFFF, true);
    }
}
