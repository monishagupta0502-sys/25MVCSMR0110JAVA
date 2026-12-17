package week3;

public class evenEx {
    public static void main(String[] args) {
         int[] a = {1 ,2 ,4,5,7,3,0,66,4,2,10};

        for (int j : a) {
            if (j % 2 == 0) {
                System.out.println(j);
            }
        }
       }
}