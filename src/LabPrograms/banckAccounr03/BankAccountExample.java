package LabPrograms.banckAccounr03;

class BankAccount{
    private double balance;
    public void SEtBalance(double balance){
        if(balance>=0){
            this.balance = balance;
        }
        else {
            System.out.println("Neagitive Balance out of amount");
        }
    }
    public double getBalance(){
        return balance;
    }
}

public class BankAccountExample {
    public static void main(String[] args) {
        BankAccount obj = new BankAccount();
        obj.SEtBalance(10000);
        System.out.println(obj.getBalance());
        BankAccount b2 = new BankAccount();
        b2.SEtBalance(-200000);
        System.out.println(b2.getBalance());
    }
}
