import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> arraylist = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            arraylist.add(i);
        }

        System.out.println(arraylist.getFirst());
        System.out.println(arraylist.getLast());
        System.out.println(arraylist.size());
        System.out.println(arraylist.remove(5));
        System.out.println(arraylist);

        //iterating

        /*for (int i = 0; i < arraylist.size(); i++) {
            System.out.println(arraylist.get(i));
        }

        for(Integer i : arraylist) {
            System.out.println(i);
        }*/


    }


}
