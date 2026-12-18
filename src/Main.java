import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextLine()) {
            return;
        }
        String firstLine = scanner.nextLine().trim();
        if (!isInt(firstLine)) {
            System.out.println("Error: invalid number of lockers");
            return;
        }
        int capacity = Integer.parseInt(firstLine);
        if (capacity < 1) {
            System.out.println("Error: invalid number of lockers");
            return;
        }

        LockerRoom room = new LockerRoom(capacity);

        if (!scanner.hasNextLine()) {
            System.out.println("Error: expected locker sizes");
            return;
        }
        String[] sizes = scanner.nextLine().trim().split(" ");
        if (sizes.length < capacity) {
            System.out.println("Error: expected " + capacity + " locker sizes");
            return;
        }

        for (int i = 0; i < capacity; i++) {
            if (!isInt(sizes[i])) {
                System.out.println("Error: a locker size must be 1-100");
                return;
            }
            int size = Integer.parseInt(sizes[i]);
            String error = room.addLocker(size);
            if (error != null) {
                System.out.println(error);
                return;
            }
        }

        System.out.println(room.getStatus());

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.equals("")) {
                continue;
            }

            String[] words = line.split(" ");
            String command = words[0];

            if (command.equals("exit")) {
                break;
            } else if (command.equals("put")) {
                if (words.length < 3) {
                    System.out.println("Error: use put <name> <size>");
                    continue;
                }
                if (!isInt(words[2])) {
                    System.out.println("Error: bag size must be a number");
                    continue;
                }
                int bagSize = Integer.parseInt(words[2]);
                Student student = new Student(words[1], bagSize);
                System.out.println(room.put(student));
            } else if (command.equals("take")) {
                if (words.length < 2) {
                    System.out.println("Error: use take <name>");
                    continue;
                }
                System.out.println(room.take(words[1]));
            } else if (command.equals("where")) {
                if (words.length < 2) {
                    System.out.println("Error: use where <name>");
                    continue;
                }
                System.out.println(room.where(words[1]));
            } else if (command.equals("status")) {
                System.out.println(room.getStatus());
            } else if (command.equals("report")) {
                System.out.println(room.getReport());
            } else if (command.equals("day")) {
                if (words.length < 2) {
                    System.out.println("Error: use day <6-digit-barcode>");
                    continue;
                }
                runTask4(words[1]);
            } else {
                System.out.println("Error: unknown command");
            }
        }
    }

    public static void runTask4(String barcode) {
        if (barcode == null || barcode.length() != 6) {
            System.out.println("Error: barcode must have 6 digits");
            return;
        }

        int[] defaultSizes = {10, 20, 20, 30, 50, 80};
        LockerRoom room = new LockerRoom(defaultSizes.length);
        for (int i = 0; i < defaultSizes.length; i++) {
            room.addLocker(defaultSizes[i]);
        }

        for (int i = 0; i < 6; i++) {
            char c = barcode.charAt(i);
            if (c < '0' || c > '9') {
                System.out.println("Error: barcode must contain only digits");
                return;
            }
            int digit = c - '0';
            int bagSize = (digit + 1) * 5;
            Student student = new Student("S" + (i + 1), bagSize);
            System.out.println(room.put(student));
        }

        System.out.println(room.take("S2"));
        System.out.println(room.take("S5"));
        System.out.println(room.put(new Student("S7", 40)));
        System.out.println(room.put(new Student("S8", 15)));
        System.out.println(room.getReport());
    }

    // Check if a string is a valid integer before Integer.parseInt
    private static boolean isInt(String text) {
        try {
            Integer.parseInt(text);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
