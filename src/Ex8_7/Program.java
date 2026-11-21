package Ex8_7;

import java.util.EnumMap;
import java.util.ArrayList;
import java.util.List;
import Ex8_6.*;

class Program implements ProgramView {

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

    // Observer lists
    private final List<ShowAddedObserver> aAddedObservers =
        new ArrayList<>();

    private final List<ShowRemovedObserver> aRemovedObservers =
        new ArrayList<>();

    public Program() {
        clear();
    }

    // Register Show Added Observer
    public void addShowAddedObserver(
        ShowAddedObserver pObserver
    ) {
        assert pObserver != null;
        aAddedObservers.add(pObserver);
    }

    // Register Show Removed Observer
    public void addShowRemovedObserver(
        ShowRemovedObserver pObserver
    ) {
        assert pObserver != null;
        aRemovedObservers.add(pObserver);
    }

    // Remove Show Added Observer
    public void removeShowAddedObserver(
        ShowAddedObserver pObserver
    ) {
        aAddedObservers.remove(pObserver);
    }

    // Remove Show Removed Observer
    public void removeShowRemovedObserver(
        ShowRemovedObserver pObserver
    ) {
        aRemovedObservers.remove(pObserver);
    }

    // Notify addition observers
    private void notifyShowAdded(Day pDay) {

        for (ShowAddedObserver observer : aAddedObservers) {

            observer.showAdded(this, pDay);
        }
    }

    // Notify removal observers
    private void notifyShowRemoved(Day pDay) {

        for (ShowRemovedObserver observer : aRemovedObservers) {

            observer.showRemoved(this, pDay);
        }
    }

    // Notify clear observers
    private void notifyProgramCleared() {

        for (ShowRemovedObserver observer : aRemovedObservers) {

            observer.programCleared(this);
        }
    }

    /**
     * Clear the program by removing all existing shows.
     */
    public void clear() {

        for (Day day : Day.values()) {
            aShows.put(day, NULL_SHOW);
        }

        notifyProgramCleared();
    }

    /**
     * Adds a new show to the program.
     */
    public void add(Show pShow, Day pDay) {

        assert pShow != null && pDay != null;

        aShows.put(pDay, pShow);

        notifyShowAdded(pDay);
    }

    /**
     * Removes a show from the program.
     */
    public void remove(Day pDay) {

        assert pDay != null;

        aShows.put(pDay, NULL_SHOW);

        notifyShowRemoved(pDay);
    }

    /**
     * Returns the show on a given day.
     */
    @Override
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