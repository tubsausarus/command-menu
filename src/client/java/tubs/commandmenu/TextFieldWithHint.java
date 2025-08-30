package tubs.commandmenu;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.text.Text;

public class TextFieldWithHint extends TextFieldWidget {
    private final TextRenderer textRenderer;
    private final String hint; // placeholder text

    public TextFieldWithHint(TextRenderer textRenderer, int x, int y, int width, int height, String hint) {
        super(textRenderer, x, y, width, height, Text.empty());
        this.textRenderer = textRenderer;
        this.hint = hint;

        // Attach change listener
        this.setChangedListener(text -> {
            if (text.isEmpty()) {
                this.setSuggestion(hint);
            } else {
                this.setSuggestion("");
            }
        });

        // Initialize with hint visible
        this.setSuggestion(hint);
    }

//    @Override
//    public void renderWidget(DrawContext context, int mouseX, int mouseY, float delta) {
//        super.renderWidget(context, mouseX, mouseY, delta);
//
//        // If empty, draw hint manually (so it's visible inside the box)
//        if (this.getText().isEmpty()) {
//            int color = 0xFFAAAAAA; // light gray
//            context.drawText(
//                    this.textRenderer,
//                    this.hint,
//                    this.getX() + 4,
//                    this.getY() + (this.height - 8) / 2,
//                    color,
//                    false
//            );
//        }
//    }
}

