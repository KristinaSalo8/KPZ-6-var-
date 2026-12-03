package task3_visitor;

import java.util.ArrayList;
import java.util.List;

/** ObjectStructure: локація. Операція виконується над усіма об'єктами одним проходом. */
public class Location {
    private final String name;
    private final List<GameObject> objects = new ArrayList<>();

    public Location(String name) { this.name = name; }

    public Location add(GameObject object) {
        objects.add(object);
        return this;
    }

    public void accept(GameVisitor visitor) {
        for (GameObject o : objects) o.accept(visitor);
    }

    public void printState() {
        System.out.println("  Локація «" + name + "»:");
        for (GameObject o : objects) System.out.println("    " + o.describe());
    }
}
