package week4;
class grandmother{
    void HairType(){
        System.out.println("curly");
    }
}
class Mother extends grandmother{

}
class  me extends Mother{
    void HairType(){
        System.out.println("More Curly");
    }
}
public class FamilyEx {
    public static void main(String[] args) {
        me obj = new me();
        obj.HairType();
    }
}
