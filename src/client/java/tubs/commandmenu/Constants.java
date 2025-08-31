package tubs.commandmenu;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Constants {
    public static final String MOD_ID = "tubs-command-menu";
    public static final Logger MY_LOGGER = LoggerFactory.getLogger(MOD_ID);
    // formerly 40 - this.textRenderer.fontHeight - 10 OR 40 - 9 - 10
    static final int TITLE_Y = 21;
    static final int BOTTOM_OF_TITLE_Y = 40;
    static final int WIDGET_HEIGHT = 20;
    static final int WIDGET_SPACING = 10;
    static final int COMMAND_BUTTON_WIDTH = 120;
    static final int BUTTON_LEFT_X = 25;
    static final int BUTTONS_PER_ROW = 3;
    static final int TEXT_FIELD_WIDTH =120;
    static final int TEXT_MAX_LENGTH = 128;
    static final int TITLE_X = 40;
}
