package semester1.practice12.task24;

public class HelpCommand implements Command {
    @Override
    public void execute() {
        System.out.println("  Довідка: доступні команди — /help, /status, /version");
    }
}

