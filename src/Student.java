public class Student {
    private String name;
    private int bagSize;

    public Student(String name, int bagSize) {
        if (name != null) {
            this.name = name;
        } else {
            this.name = "";
        }
        setBagSize(bagSize);
    }

    public String getName() {
        return name;
    }

    public int getBagSize() {
        return bagSize;
    }

    // Bag size must be between 1 and 100 liters
    public boolean setBagSize(int size) {
        if (size < 1 || size > 100) {
            return false;
        }
        this.bagSize = size;
        return true;
    }
}
