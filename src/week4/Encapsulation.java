package week4;
class student{
    int sid;
    String sname;

    public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
        if (sid>0){
        this.sid = sid;
        }
    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }
}
public class Encapsulation {
    public static void main(String[] args) {
        student obj = new student();
        obj.setSid(102);
        obj.setSname("Monisha");

    }
}
/*
Encapsulation

Binding data and methods together in an single entity
(it protects data through methods)
keep variable private
access variables through methods
 */