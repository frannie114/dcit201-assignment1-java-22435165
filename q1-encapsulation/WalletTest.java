// Name: Wilson Francisca Naa Ayorkor
// Student ID: 22435165
// Question 1 Encapsulation

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet afia = new MoMoWallet("Afia Konadu", "0242143657", "4321");
        MoMoWallet yaw = new MoMoWallet("Yaw Badu", "0209867345", "1234");
        System.out.println("Valid deposit: " + afia.deposit(8000));
        System.out.println("Invalid deposit: " + afia.deposit(-5));
        System.out.println("Wrong PIN: " + afia.withdraw(150,"0001"));
        System.out.println("Withdraw: " + afia.withdraw(1050, "4321"));
        System.out.println("Transfer: " + afia.transfer(yaw, 300, "4321"));
        System.out.println("Over balance: " + yaw.withdraw(900, "1234"));
        System.out.println("Over daily limit: " + afia.withdraw(4000, "4321"));
        System.out.println("PIN change: " + afia.changePin("4321", "5678"));
        try {
            new MoMoWallet("Bad", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        System.out.println(afia);
        System.out.println(yaw);
    }
}