package Ex8_7;

import Ex8_6.*;

public class DummyObserver implements
        ShowAddedObserver,
        ShowRemovedObserver {

    // Handle Show Added Event
    @Override
    public void showAdded(
        ProgramView pProgram,
        Program.Day pDay
    ) {

        System.out.println("Event: SHOW ADDED");

        // Pull data from Program
        Show show = pProgram.get(pDay);

        System.out.println("Day: " + pDay);

        System.out.println(
            "Show: " + show.description()
        );

        System.out.println("-------------------------");
    }

    // Handle Show Removed Event
    @Override
    public void showRemoved(
        ProgramView pProgram,
        Program.Day pDay
    ) {

        System.out.println("Event: SHOW REMOVED");

        // Pull data from Program
        Show show = pProgram.get(pDay);

        System.out.println("Day: " + pDay);

        System.out.println(
            "Show: " + show.description()
        );

        System.out.println("-------------------------");
    }

    // Handle Program Cleared Event
    @Override
    public void programCleared(ProgramView pProgram) {

        System.out.println("Event: PROGRAM CLEARED");

        // Pull all shows from Program
        for (Program.Day day : Program.Day.values()) {

            Show show = pProgram.get(day);

            System.out.println(
                day + ": " + show.description()
            );
        }

        System.out.println("-------------------------");
    }
}