import java.sql.Array;
import java.util.ArrayList;

class Bag {
    ArrayList<Object> bag = new ArrayList<>();

    void add(Object toAdd) {
        // Adds to the list
        bag.add(toAdd);
        System.out.println("Added an instance of " + toAdd + " to the bag.");
    }

    void remove(Object toRemove) {
        // Iterates through the list to see if the thing exists
        for (int i = 0; i < bag.size(); i++) {
            if (bag.get(i) == toRemove) { // Will only remove one instance if it is found
                bag.remove(i);
                System.out.println("Removed an instance of " + toRemove + " from the bag.");
                break;
            }
        }
    }

    boolean contains(Object toSearch) {
        // Iterates through list to see if toSearch exists within
        for (Object o : bag) {
            if (o == toSearch) {
                System.out.println("Found " + toSearch + " in the bag.");
                return true; // Returns true if found
            }
        }
        System.out.println("Did not find " + toSearch + " in the bag.");
        return false; // Returns false if nothing was found
    }

    int count(Object toSearch) {
        // Iterates through list to find the number of times something appears in the bag
        int num = 0;
        for (Object o : bag) {
            if (o == toSearch) {
                num += 1;
            }
        }
        System.out.println("Found " + num + " of " + toSearch + " in the bag.");
        return num;
    }

    void printcontents() {
        System.out.println("Bag Contents: ");
        for (Object o : bag) {
            System.out.println(o);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Bag stuff = new Bag();
        // Adding things to bag
        stuff.add("Apple");
        stuff.add("Potato");
        stuff.add(42);
        stuff.add(false);
        stuff.add("Potato");
        stuff.add("Bingus");
        stuff.printcontents();

        // Testing contains()
        stuff.contains("Potato");
        stuff.contains(false);
        stuff.contains(24);

        // Testing count()
        stuff.count("Potato");
        stuff.count(63);

        // Removing
        stuff.remove("Apple");
        stuff.printcontents();

        // Checking the bag after removing Apple
        stuff.contains("Apple");
        stuff.count("Apple");
    }
}