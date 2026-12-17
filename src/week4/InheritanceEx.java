package week4;
class father{
    int height(){
        return 510;
    }

}
class offspring extends father{
    int height(){
        return 6;
    }
}

public class InheritanceEx {
    public static void main(String[] args) {
        offspring obj = new offspring();
        System.out.println(obj.height());
    }
}
/*
Inheritance
acquiring properties and methods from i class to another class

total 3

single
multi level
hierarchical

java doesnt support multiple and hybrid
 */
