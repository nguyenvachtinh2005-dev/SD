package Ex8_7;

import Ex8_6.*;

public class Main {

    public static void main(String[] args) {

        Program program = new Program();
        DummyObserver observer = new DummyObserver();
        program.addShowAddedObserver(observer);
        program.addShowRemovedObserver(observer);

        Show movie = new Show() {

            public String description() {
                return "Avengers Movie";
            }

            public int runningTime() {
                return 120;
            }

            public Show copy() {
                return this;
            }
        };

        System.out.println("1. ADD SHOW");
        program.add(movie, Program.Day.MONDAY);

        System.out.println("2. REMOVE SHOW");
        program.remove(Program.Day.MONDAY);

        System.out.println("3. ADD SHOW");
        program.add(movie, Program.Day.FRIDAY);

        System.out.println("4. CLEAR PROGRAM");
        program.clear();
        System.out.println("CURRENT PROGRAM:");
        System.out.println(program);
    }
}