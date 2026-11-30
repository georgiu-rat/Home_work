package semester1.practice12.task24;

public class StatusCommand implements Command {
    @Override
    public void execute() {
        System.out.println("  Статус: система працює у штатному режимі.");
    }
}
