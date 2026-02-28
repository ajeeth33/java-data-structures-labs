public class Main {
    public static void main(String[] args) {
        LinkedPositionalList<String> itinerary = new LinkedPositionalList<>();

        // Add stops
        itinerary.addLast("Airport");
        itinerary.addLast("Eiffel Tower");
        itinerary.addLast("Louvre Museum");
        itinerary.addLast("Hotel");

        // Insert a stop AFTER "Eiffel Tower"
        Position<String> p = itinerary.first();
        while (p != null && !p.getElement().equals("Eiffel Tower")) {
            p = itinerary.after(p);
        }
        if (p != null) {
            itinerary.addAfter(p, "Cafe Stop");
        }

        // Insert a stop BEFORE "Hotel"
        Position<String> last = itinerary.last();
        if (last != null && last.getElement().equals("Hotel")) {
            itinerary.addBefore(last, "Dinner");
        }

        // Print final itinerary using for-each (proves iterator works)
        System.out.println("Final Itinerary:");
        int i = 1;
        for (String stop : itinerary) {
            System.out.println(i + ". " + stop);
            i++;
        }
    }
}
