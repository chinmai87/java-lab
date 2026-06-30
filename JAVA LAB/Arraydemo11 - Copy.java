import java.util.ArrayList;

public class Arraydemo11 {
    public static void main(String[] args) {


        ArrayList<Integer> l1 = new ArrayList<>();
        l1.add(10);
        l1.add(20);
        l1.add(30);
        l1.add(50);
        l1.add(50);  //duplicate element
        l1.add(60);
        l1.add(70);
        l1.add(70);//duplicate element
        l1.add(90);

        System.out.println("" + l1);

        ArrayList<Integer> l2 = new ArrayList<>();
        l2.add(50);
        l2.add(70);

        l1.removeAll(l2);


        System.out.println("" + l1);
    }
}