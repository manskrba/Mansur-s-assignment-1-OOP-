public class Locker {
    private int number;
    private int size;
    private Student owner;

    public Locker(int number, int size) {
        this.number = number;
        if (size >= 1 && size <= 100) {
            this.size = size;
        } else {
            this.size = 0; // invalid size
        }
        this.owner = null;
    }

    public int getNumber() {
        return number;
    }

    public int getSize() {
        return size;
    }

    public Student getOwner() {
        return owner;
    }

    public boolean isFree() {
        return owner == null;
    }

    // Put a student's bag into this locker if it is free and fits
    public boolean put(Student student) {
        if (!isFree() || student == null) {
            return false;
        }
        if (student.getBagSize() < 1 || student.getBagSize() > size) {
            return false;
        }
        this.owner = student;
        return true;
    }

    // Remove the bag and make the locker free again
    public Student take() {
        Student previous = owner;
        owner = null;
        return previous;
    }

    public int getEmptySpace() {
        if (owner == null) {
            return size;
        }
        return size - owner.getBagSize();
    }
}
