import java.util.*;

public class task4 {

    //  Sort list
    public static void sortList(List<? extends Number> list) {
        Collections.sort((List<Number>) list, new Comparator<Number>(){
            public int compare(Number a, Number b) {
                return Double.compare(a.doubleValue(), b.doubleValue());
            }
        });
    }

    //  Sum
    public static double getSum(List<? extends Number> list) {
        double sum = 0;
        for (Number n : list) {
            sum += n.doubleValue();
        }
        return sum;
    }

    // Max
    public static double getMax(List<? extends Number> list) {
        double max = Double.MIN_VALUE;
        for (Number n : list) {
            if (n.doubleValue() > max) {
                max = n.doubleValue();
            }
        }
        return max;
    }

    public static void main(String[] args) {

        // Mixed list
        List<Number> list = new ArrayList<>();
        list.add(10);     // Integer
        list.add(5.5);    // Double
        list.add(20);
        list.add(3.2);

        // Sort
        sortList(list);

        // Sum & Max
        double sum = getSum(list);
        double max = getMax(list);

        // Output
        System.out.println("Sorted List: " + list);
        System.out.println("Sum: " + sum);
        System.out.println("Max: " + max);
    }
}