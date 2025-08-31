package tubs.commandmenu;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.Selectable;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.ElementListWidget;
import net.minecraft.text.Text;

import java.util.ArrayList;

import static tubs.commandmenu.Constants.*;

public class ScrollableEditCommandMenuScreen extends Screen {
    private EditListWidget buttonList;
    private final static String menuTitle = "Scrollable Menu";
    private final static int ROW_HEIGHT = 24; // originally 24

    public ScrollableEditCommandMenuScreen() {
        super(Text.literal(menuTitle));
    }

    @Override
    protected void init() {
        MY_LOGGER.info("Opening Scrollable edit menu");
        this.buttonList = new EditListWidget(this.client, this.width, this.height -40, 40, this.height - 40, ROW_HEIGHT);
        this.addSelectableChild(this.buttonList);
        this.addDrawableChild(this.buttonList);

        ArrayList<Command> myCommandList = CommandList.getCommandList();

        // Example: command list rows worth of buttons
        for (int i = 0; i < myCommandList.size(); i++) {
            final int index = i;
            final String commandString = myCommandList.get(index).getCommand();
            ButtonWidget command = ButtonWidget.builder(Text.literal("/" + commandString), b -> {
                System.out.println("Command at index: " + index + " and value: '/"+commandString+"' clicked!");
            }).dimensions(0, 0, COMMAND_BUTTON_WIDTH, WIDGET_HEIGHT).build();

            this.buttonList.addEditListRow(new EditListRow(command, index));
        }
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        // clear background first
        this.renderBackground(context, mouseX, mouseY, delta);

        // draw widgets (button list, buttons, etc.)
        super.render(context, mouseX, mouseY, delta);

        // custom foreground stuff like titles
        context.drawCenteredTextWithShadow(this.textRenderer,
                menuTitle,
                this.width / 2,
                15,
                0xFFFFFF
        );
    }

    // 🔹 Inner class for scrollable list
    private static class EditListWidget extends ElementListWidget<EditListRow> {
        public EditListWidget(MinecraftClient client, int width, int height, int top, int bottom, int itemHeight) {
            super(client, width, height, top, bottom, itemHeight);
            // Don’t center the content vertically; align it to the top
            this.centerListVertically = false; // protected in parent
        }

        // Make one scroll notch move exactly one row
        @Override
        protected double getDeltaYPerScroll() {
            return this.itemHeight; // default is ~10; we want 1 row per notch
        }

        protected int getChildrenSize(){
            return children().size();
        }

        // (Optional) make rows span the list width and place scrollbar nicely
        @Override public int getRowWidth() { return this.width - 12; }
        @Override protected int getScrollbarX() { return this.getRowLeft() + this.getRowWidth(); }

        // Public helper so your Screen can add rows
        public void addEditListRow(EditListRow row) {
            super.addEntry(row);
            MY_LOGGER.info("[Tubs DEBUG]: {}", getChildrenSize());
        }
    }


    // contains 2 buttons per row atm
    private static class EditListRow extends ElementListWidget.Entry<EditListRow> {
        private final ButtonWidget command, edit, delete, up, down; // need these for later
        private final int listIndex; // need this for later
        private final int SMALL_BUTTON_WIDTH = 40;

        public EditListRow(ButtonWidget command, int listIndex) {
            this.command = command;
            this.listIndex = listIndex;

            this.edit = ButtonWidget.builder(Text.literal("Edit"), b -> {
                System.out.println("Edit " + listIndex + " clicked!");
            }).dimensions(0, 0, SMALL_BUTTON_WIDTH, WIDGET_HEIGHT).build();

            this.delete = ButtonWidget.builder(Text.literal("Delete"), b -> {
                System.out.println("Delete " + listIndex + " clicked!");
            }).dimensions(0, 0, SMALL_BUTTON_WIDTH, WIDGET_HEIGHT).build();

            this.up = ButtonWidget.builder(Text.literal("Up"), b -> {
                System.out.println("Up clicked!");
            }).dimensions(0, 0, SMALL_BUTTON_WIDTH, WIDGET_HEIGHT).build();

            this.down = ButtonWidget.builder(Text.literal("Down"), b -> {
                System.out.println("Down clicked!");
            }).dimensions(0, 0, SMALL_BUTTON_WIDTH, WIDGET_HEIGHT).build();
        }

        @Override
        public void render(DrawContext context, int index, int y, int x, int rowWidth, int rowHeight,
                           int mouseX, int mouseY, boolean hovered, float delta) {
            int spacing = 10;// originally 10


            // position buttons centered in the row height
            this.command.setPosition(x + spacing, y + (rowHeight - WIDGET_HEIGHT) / 2);
            this.edit.setPosition(this.command.getX() + this.command.getWidth() + spacing, y + (rowHeight - WIDGET_HEIGHT) / 2);
            this.up.setPosition(this.edit.getX() + this.edit.getWidth() + spacing, y + (rowHeight - WIDGET_HEIGHT) / 2);
            this.down.setPosition(this.up.getX() + this.up.getWidth() + spacing, y + (rowHeight - WIDGET_HEIGHT) / 2);

            // render buttons
            this.command.render(context, mouseX, mouseY, delta);
            this.edit.render(context, mouseX, mouseY, delta);
            this.up.render(context, mouseX, mouseY, delta);
            this.down.render(context, mouseX, mouseY, delta);
        }


        @Override
        public java.util.List<? extends Element> children() {
            return java.util.List.of(command,edit);
        }

        @Override
        public java.util.List<? extends Selectable> selectableChildren() {
            return java.util.List.of(command, edit);
        }
    }
}

