package tubs.commandmenu;

import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.text.Text;

public class TextFieldWithHint extends TextFieldWidget {

    public TextFieldWithHint(TextRenderer textRenderer, int x, int y, int width, int height, String hint) {
        super(textRenderer, x, y, width, height, Text.empty());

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
}

