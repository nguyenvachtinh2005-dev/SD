package Ex8_6;

import java.util.EnumMap;
import java.util.ArrayList;
import java.util.List;

class Program {

    public enum Day {
        MONDAY, TUESDAY, WEDNESDAY,
        THURSDAY, FRIDAY, SATURDAY, SUNDAY
    }

    // Null Show
    private static final Show NULL_SHOW = createNullShow();

    private static Show createNullShow() {
        return new Show() {

            public String description() {
                return "";
            }

            public int runningTime() {
                return 0;
            }

            public Show copy() {
                return createNullShow();
            }

            public int hashCode() {
                return 0;
            }

            public boolean equals(Object pObject) {
                return pObject != null
                    && pObject.getClass() == this.getClass();
            }
        };
    }

    private final EnumMap<Day, Show> aShows =
        new EnumMap<>(Day.class);

    // Observer list
    private final List<ProgramObserver> aObservers =
        new ArrayList<>();

    public Program() {
        clear();
    }

    // Register observer
    public void addObserver(ProgramObserver pObserver) {
        assert pObserver != null;
        aObservers.add(pObserver);
    }

    // Remove observer
    public void removeObserver(ProgramObserver pObserver) {
        aObservers.remove(pObserver);
    }

    // Notify observers using PUSH strategy
    private void notifyObservers(
        String pEvent,
        Day pDay,
        Show pShow
    ) {
        for (ProgramObserver observer : aObservers) {
            observer.update(pEvent, pDay, pShow);
        }
    }

    /**
     * Clear the program by removing all existing shows.
     */
    public void clear() {

        for (Day day : Day.values()) {
            aShows.put(day, NULL_SHOW);
        }

        notifyObservers("CLEAR", null, null);
    }

    /**
     * Adds a new show to the program.
     */
    public void add(Show pShow, Day pDay) {

        assert pShow != null && pDay != null;

        aShows.put(pDay, pShow);

        notifyObservers("ADD", pDay, pShow);
    }

    /**
     * Removes a show from the program.
     */
    public void remove(Day pDay) {

        assert pDay != null;

        aShows.put(pDay, NULL_SHOW);

        notifyObservers("REMOVE", pDay, NULL_SHOW);
    }

    /**
     * Returns a copy of the show on a given day.
     */
    public Show get(Day pDay) {

        assert pDay != null;

        return aShows.get(pDay);
    }

    @Override
    public String toString() {

        StringBuilder result = new StringBuilder();

        for (Day day : aShows.keySet()) {

            if (aShows.containsKey(day)) {

                result.append(String.format("%9s", day.name()))
                    .append(": ")
                    .append(aShows.get(day).description())
                    .append("\n");
            }
        }

        return result.toString();
    }
}