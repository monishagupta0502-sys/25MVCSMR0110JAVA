package week1;

public class factorials {
    public static void main(String[] args) {
        int n = 4;
        int p = 1;

        for (int i = 1; i<=n; i++){
            if(n==0){
                p = 1;
            }
            else{
                p*=i;
            }

        }
        System.out.println(p);
    }
}
