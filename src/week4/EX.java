package week4;
class teashop{
    String branch;
    int cups_sold;
    int emps;
    public void setBranch(String branch) {
        this.branch = branch;
    }
    public void setCups_sold(int cups_sold) {
        this.cups_sold = cups_sold;
    }

    public void setEmps(int emps) {
        this.emps = emps;
    }
    public void display() {
        System.out.println("Branch: " + branch);
        System.out.println("Cups Sold: " + cups_sold);
        System.out.println("Employees: " + emps);
    }
}
public class EX {
    public static void main(String[] args) {
        teashop obj = new teashop();
        obj.setBranch("irgufio");
        obj.setCups_sold(1000);
        obj.setEmps(18);
        obj.display();
    }
}
