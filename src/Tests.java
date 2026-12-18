public class Tests {
    private static int testNumber = 0;
    private static int passed = 0;

    public static void main(String[] args) {
        LockerRoom room = createDefaultRoom();

        check("put Aliya 15", "Aliya -> locker 2 (20 l)", room.put(new Student("Aliya", 15)));
        check("put Erlan 20 (exact fit)", "Erlan -> locker 3 (20 l)", room.put(new Student("Erlan", 20)));
        check("put Dias 25", "Dias -> locker 4 (30 l)", room.put(new Student("Dias", 25)));
        check("put Timur 90", "Error: no free locker for Timur", room.put(new Student("Timur", 90)));
        check("put Aliya 5 (duplicate)", "Error: Aliya already has a locker", room.put(new Student("Aliya", 5)));
        check("put Dana 120 (too big)", "Error: a bag must have 1-100 l", room.put(new Student("Dana", 120)));
        check("put Dana 0 (too small)", "Error: a bag must have 1-100 l", room.put(new Student("Dana", 0)));
        check("take Aliya", "Aliya took the bag from locker 2", room.take("Aliya"));
        check("take Bob (no locker)", "Error: Bob has no locker", room.take("Bob"));
        check("where Dias", "Dias: locker 4", room.where("Dias"));
        check("where Bob", "Error: Bob has no locker", room.where("Bob"));

        LockerRoom badRoom = new LockerRoom(3);
        check("addLocker 0 (invalid)", "Error: a locker size must be 1-100", badRoom.addLocker(0));

        System.out.println("\nPassed " + passed + " of " + testNumber + " tests.");

        System.out.println("\n--- Task 4 check (barcode 262081) ---");
        Main.runTask4("262081");
    }

    private static LockerRoom createDefaultRoom() {
        LockerRoom room = new LockerRoom(6);
        int[] sizes = {10, 20, 20, 30, 50, 80};
        for (int i = 0; i < sizes.length; i++) {
            room.addLocker(sizes[i]);
        }
        return room;
    }

    private static void check(String input, String expected, String actual) {
        testNumber++;
        String result;
        if (expected.equals(actual)) {
            passed++;
            result = "PASS";
        } else {
            result = "FAIL";
        }
        System.out.println(testNumber + " | " + input + " | " + expected + " | " + actual + " | " + result);
    }
}
