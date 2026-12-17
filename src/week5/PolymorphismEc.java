package week5;

class mat{
    int add (int a, int b){
        return a+b;
    }
    int add (int a, int b, int c){
        return a+b+c;
    }
}

public class PolymorphismEc {
    public static void main(String[] args) {

        mat obj =  new mat();
        int res1 = obj.add(10,20);
        int res2 =  obj.add(22,77,88);

        System.out.println(res1);
        System.out.println(res2);

    }
}
/*
polymorphism are of 2 types
compilation polymorphism
runtime polymorphism

compilation polymorphism :

same class
method name should be same
return type should be same

no of parameters should be same


runtime polymorphism:
multiple classes
method names should be same
return type should be same
no of parameters should be same


 */