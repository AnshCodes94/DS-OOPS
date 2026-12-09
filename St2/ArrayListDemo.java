import java.util.*;
public class ArrayListDemo {
    public static void main(String[] args){
       Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
       ArrayList<Integer> list = new ArrayList<>();
       for (int i = 0; i < n; i++){
        list.add(sc.nextInt());
       } 
       System.out.println("Original list: " + list);
       System.out.println("After update: " + list.set(1,95));
       System.out.println("After remove: " + list.remove(3));
       System.out.println("After adding: " + list.add(88));
       System.out.println("contains 90: " + list.contains(90));
       System.out.println("final list: " + list);

       sc.close();
    }
}
