package week5;

import org.w3c.dom.ls.LSOutput;

class grandmother{

}
class mother extends grandmother{

}
class daughter extends mother{

}


public class InstanceOfExample {
    public static void main(String[] args) {
        daughter obj = new daughter();
        System.out.println(obj instanceof daughter);
        System.out.println(obj instanceof mother);
        System.out.println(obj instanceof grandmother);

        mother obk = new mother();
        System.out.println();
        System.out.println(obk instanceof daughter);
        System.out.println(obk instanceof mother);
        System.out.println(obk instanceof grandmother);

        grandmother omm = new grandmother();
        System.out.println();
        System.out.println(omm instanceof daughter);
        System.out.println(omm instanceof mother);
        System.out.println(omm instanceof grandmother);
    }


}
/*

 */
