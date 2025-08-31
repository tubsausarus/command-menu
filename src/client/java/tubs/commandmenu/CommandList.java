package tubs.commandmenu;

import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

import static tubs.commandmenu.Constants.MY_LOGGER;


public class CommandList {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final File FILE = new File("config/command-menu_commandlist.json");

    private static ArrayList<Command> CommandList = new ArrayList<>();

    public static void load() {
        try {
            if (!FILE.exists()) {
                saveDefault();
            }

            try (FileReader reader = new FileReader(FILE)) {
                Type listType = new TypeToken<List<Command>>(){}.getType();
                List<Command> rawEntries = GSON.fromJson(reader, listType);

                CommandList = new ArrayList<>(rawEntries);
            }

            MY_LOGGER.info("[CommandMenu] Loaded command list: {} entries", CommandList.size());

        } catch (Exception e) {
            MY_LOGGER.error(e.getLocalizedMessage());
        }
    }

    private static void saveDefault() {
        try {
            File parent = FILE.getParentFile();
            if (parent != null && !parent.exists()) {
                if (!parent.mkdirs()) {
                    MY_LOGGER.warn("[CommandMenu] Warning: Failed to create config directory {}", parent.getAbsolutePath());
                }
            }

            try (FileWriter writer = new FileWriter(FILE)) {
                // default: ignore magma blocks + seeds
                GSON.toJson(List.of(
                        new Command("Warp Ygg", "warp yggdrasil"),
                        new Command("My Town", "t spawn")
                ), writer);
            }

            MY_LOGGER.info("[CommandMenu] Created default command list config");
        } catch (Exception e) {
            MY_LOGGER.error(e.getLocalizedMessage());
        }
    }

    private static void save() {
        try (FileWriter writer = new FileWriter(FILE)) {
            GSON.toJson(CommandList, writer);
            MY_LOGGER.info("[CommandMenu] Saved command list ({} entries)", CommandList.size());
        } catch (Exception e) {
            MY_LOGGER.error(e.getLocalizedMessage());
        }
    }

    public static ArrayList<Command> getCommandList() {
        return CommandList;
    }

    public static void addCommand(String buttonText, String commandText){
        // Don't creat Command with missing pieces
        if(buttonText.isEmpty() || commandText.isEmpty()){
            return;
        }
         String safeCommandText = commandText;
        // prevents users from saving a bad command
        if(safeCommandText.charAt(0) == '/'){
            safeCommandText = commandText.substring(1);
        }


        CommandList.add(new Command(buttonText,safeCommandText));
        save();
        load();
    }

    public static void removeCommand(String buttonText, String commandText){
        MY_LOGGER.info("Attempting to remove button with text: {} and command: {}", buttonText, commandText);
        //There is probably a better way to do this XD
        for (int i =0; i<CommandList.size(); i++) {
            Command currentCommand = CommandList.get(i);
            if(currentCommand.getButtonText().equals(buttonText) && currentCommand.getCommand().equals(commandText)){
                CommandList.remove(i);
                break;
            }
        }
        save();
        load();
    }

}
