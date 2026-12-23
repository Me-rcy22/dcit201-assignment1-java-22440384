// Name: Mercy Akanyele | ID: 22440384 | Question: Q1
public class WalletTest {
    public static void main(String[] args) {
        MomoWallet mercy = new MomoWallet("Mercy Akanyele", "0247591036", "1234");
        MomoWallet solomon = new MomoWallet("Solomon Akanyele", "0504150665", "4321");

        System.out.println("Valid deposit: " + mercy.deposit(6000.0));
        System.out.println("Invalid deposit (-50): " + mercy.deposit(-50.0));

        System.out.println("Withdraw wrong PIN: " + mercy.withdraw(200.0, "9999"));
        System.out.println("Withdraw 500.0: " + mercy.withdraw(500.0, "1234"));

        System.out.println("Transfer 1000.0 to solomon: " + mercy.transfer(solomon, 2000.0, "1234"));
        System.out.println("Transfer to self (rejected): " + mercy.transfer(mercy, 200.0, "1234"));
        System.out.println("Transfer to null (rejected): " + mercy.transfer(null, 300.0, "1234"));

        System.out.println("Withdraw > balance: " + mercy.withdraw(99999.0, "1234"));
        System.out.println("Withdraw > daily limit (4000 more): " + mercy.withdraw(4000.0, "1234"));

        System.out.println("Change PIN: " + mercy.changePin("1234", "5678"));
        System.out.println("Withdraw with new PIN (200.0): " + mercy.withdraw(200.0, "5678"));

        try {
            new MomoWallet("Invalid User", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone: " + e.getMessage());
        }

        System.out.println(mercy + " | Txns: " + mercy.getTransactionCount());
        System.out.println(solomon + " | Txns: " + solomon.getTransactionCount());
    }
}