import java.util.ArrayList;

public class App {

    public static int random(int min, int max) {
        return (int) (Math.random() * (max - min + 1)) + min;
    }

    public static ArrayList<Integer> randomArrayList(int size) {
        ArrayList<Integer> list = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            list.add(random(0, 100));
        }
        return list;
    }

    public static int arrayListSum(ArrayList<Integer> list) {
        int total = 0;
        for (int i = 0; i < list.size(); i++) {
            total += list.get(i);
        }
        return total;
    }

    public static double arrayListAverage(ArrayList<Integer> list) {
        return (arrayListSum(list) * 1.0 / list.size());
    }

    public static int arrayListMax(ArrayList<Integer> list) {
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) > max)
                max = list.get(i);
        }
        return max;
    }

    public static int arrayListMin(ArrayList<Integer> list) {
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) < min)
                min = list.get(i);
        }
        return min;
    }

    public static void main(String[] args) throws Exception {
        ArrayList<Integer> list = randomArrayList(random(10, 20));
        System.out.println(list);
        System.out.println("Suma: " + arrayListSum(list));
        System.out.println("Media: " + arrayListAverage(list));
        System.out.println("Máximo: " + arrayListMax(list));
        System.out.println("Mínimo: " + arrayListMin(list));
    }
}
