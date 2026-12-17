package week4;
class googleAccount{
    String Email;
    String username;
    int passcode;

    public String getEmail() {
        return "45678";
    }

    public String getUsername() {
        return "yggdciug";
    }

    public void setPasscode(int passcode, String Email) {
        this.passcode=passcode;
        this.Email = Email;
    }
}

public class Encapsution_1 {
    public static void main(String[] args) {
        googleAccount obj = new googleAccount();
        System.out.println(obj.getEmail());
        System.out.println(obj.getUsername());


    }
}
