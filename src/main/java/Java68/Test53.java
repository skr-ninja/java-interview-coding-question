package Java68;


public class Test53 {

    boolean isPrinting = true;

    public synchronized void odd(int num) {
        while (!isPrinting) {

            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("Odd=======" + num);
        isPrinting = false;
        notify();

    }

    public synchronized void even(int num) {
        while (isPrinting) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        notify();
        System.out.println("Even=======" + num);
        isPrinting = true;

    }

    public static void main(String[] args) {

        Test53 test53 = new Test53();

        Runnable odd = () -> {
            for (int i = 1; i <= 10; i += 2) {
                test53.odd(i);
            }
        };

        Runnable even = () -> {
            for (int i = 2; i <= 10; i+=2) {
                test53.even(i);
            }
        };

        new Thread(odd).start();
        new Thread(even).start();


        String str1 = "Java";
        String  str2 = new String("Java");
        System.out.println(str1 == str2);
        System.out.println(str1.equals(str2));
        System.out.println(str1.hashCode() == str2.hashCode());
        System.out.println(str1.hashCode());
        System.out.println(str2.hashCode());
    }
}
