public class LinerSerch {

    public static int LinerSerch(int number[], int key) {

        for (int i = 0; i < number.length; i++) {

            if (number[i] == key) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        int number[] = {2, 3, 5, 66, 77, 88, 99};

        int key = 5;

        int index = LinerSerch(number, key);

        if (index == -1) {
            System.out.println("Not found");
        } else {
            System.out.println("Key element index: " + index);
        }
    }
}
