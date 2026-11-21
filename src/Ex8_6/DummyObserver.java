package Ex8_6;

public class DummyObserver implements ProgramObserver {

    @Override
    public void update(
        String event,
        Program.Day day,
        Show show
    ) {

        System.out.println("Event received: " + event);

        if (day != null) {
            System.out.println("Day: " + day);
        }

        if (show != null) {
            System.out.println(
                "Show: " + show.description()
            );
        }

        System.out.println("-------------------------");
    }
}