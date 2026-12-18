public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 0) {
            capacity = 0;
        }
        this.lockers = new Locker[capacity];
        this.count = 0;
    }

    public int getCount() {
        return count;
    }

    // Add a new locker with number = count + 1
    public String addLocker(int size) {
        if (size < 1 || size > 100) {
            return "Error: a locker size must be 1-100";
        }
        if (count >= lockers.length) {
            return "Error: locker room is full";
        }
        lockers[count] = new Locker(count + 1, size);
        count++;
        return null;
    }

    // Rule 2 & 3: find the smallest free locker that fits (tie -> smaller number)
    public String put(Student student) {
        if (student == null || student.getName().equals("")) {
            return "Error: invalid student name";
        }
        if (student.getBagSize() < 1 || student.getBagSize() > 100) {
            return "Error: a bag must have 1-100 l";
        }
        if (findLockerByName(student.getName()) != null) {
            return "Error: " + student.getName() + " already has a locker";
        }

        Locker best = null;
        for (int i = 0; i < count; i++) {
            Locker current = lockers[i];
            if (current.isFree() && current.getSize() >= student.getBagSize()) {
                if (best == null || current.getSize() < best.getSize()) {
                    best = current;
                } else if (current.getSize() == best.getSize() && current.getNumber() < best.getNumber()) {
                    best = current;
                }
            }
        }

        if (best == null) {
            return "Error: no free locker for " + student.getName();
        }

        best.put(student);
        return student.getName() + " -> locker " + best.getNumber() + " (" + best.getSize() + " l)";
    }

    public String take(String name) {
        Locker locker = findLockerByName(name);
        if (locker == null) {
            return "Error: " + name + " has no locker";
        }
        locker.take();
        return name + " took the bag from locker " + locker.getNumber();
    }

    public String where(String name) {
        Locker locker = findLockerByName(name);
        if (locker == null) {
            return "Error: " + name + " has no locker";
        }
        return name + ": locker " + locker.getNumber();
    }

    public String getStatus() {
        String result = "";
        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];
            result += "Locker " + l.getNumber() + " (" + l.getSize() + " l): ";
            if (l.isFree()) {
                result += "free";
            } else {
                result += l.getOwner().getName() + ", bag " + l.getOwner().getBagSize() + " l";
            }
            if (i < count - 1) {
                result += "\n";
            }
        }
        return result;
    }

    public String getReport() {
        String result = "";
        int occupiedCount = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int bagsVolume = 0;
        int emptyVolume = 0;

        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];
            result += "Locker " + l.getNumber() + " (" + l.getSize() + " l): ";
            if (l.isFree()) {
                freeVolume += l.getSize();
                result += "free\n";
            } else {
                occupiedCount++;
                int bag = l.getOwner().getBagSize();
                int empty = l.getEmptySpace();
                occupiedVolume += l.getSize();
                bagsVolume += bag;
                emptyVolume += empty;

                result += l.getOwner().getName() + ", bag " + bag + " l, empty " + empty + " l\n";
            }
        }

        result += "Occupied lockers: " + occupiedCount + " of " + count + "\n";
        result += "Free volume: " + freeVolume + " l\n";
        result += "Occupied volume: " + occupiedVolume + " l (bags " + bagsVolume + " l, empty " + emptyVolume + " l)";
        return result;
    }

    // Helper method to find which locker a student currently uses
    private Locker findLockerByName(String name) {
        if (name == null) {
            return null;
        }
        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];
            if (!l.isFree() && l.getOwner().getName().equals(name)) {
                return l;
            }
        }
        return null;
    }
}
