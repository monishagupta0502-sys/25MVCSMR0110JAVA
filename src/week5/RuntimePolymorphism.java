package week5;

class mydad{
    void laddu(){
        System.out.println("mydad won");
    }
}

class me extends mydad{
    void laddu(){
        System.out.println("mydad won");
    }
    void jumka(){
        System.out.println("jumka");
    }
}

public class RuntimePolymorphism {
    public static void main(String[] args) {
//        mydad obj1 = new mydad();
//        me obj2 = new me();

        mydad obj = new me();
        me obj3 = new me();
        obj3.jumka();
    }
}
