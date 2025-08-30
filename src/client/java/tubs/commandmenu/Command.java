package tubs.commandmenu;

public class Command {
    private String command;
    private String buttonText;

    public Command(String buttonText, String command){
        setCommand(command);
        setButtonText(buttonText);
    }

    private void setCommand(String value){
        command = value;
    }

    public String getCommand(){
        return command;
    }

    private void setButtonText(String value){
        buttonText = value;
    }
    public String getButtonText(){
        return buttonText;
    }

}
