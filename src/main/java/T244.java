import java.util.Arrays;
import java.util.List;


public final class T244 {

  /*  private final String name;
    private final double salary;
    private final List<String> list = new ArrayList<>();
    public T244(String name, double salary, List<String> list) {
        this.name = name;
        this.salary = salary;
        this.list = new ArrayList<>(list);
    }
    public String getName() {
        return name;
    }
    public double getSalary() {
        return salary;
    }
    public List<String> getList() {
        return Collections.unmodifiableList(list);
    }*/

    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(10, 1, 9, 8, 5, 6);
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

       for(int num : list) {

           if(num > largest) {
               secondLargest = largest;
               largest = num;
           }
           else if(num > secondLargest && num != largest) {
               secondLargest = num;
           }

       }

       System.out.println(secondLargest);


    }
}
