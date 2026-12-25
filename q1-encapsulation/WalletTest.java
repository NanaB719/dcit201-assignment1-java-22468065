// Name: Sackey Nana Banyin Kwamena
//  Student ID: 22468065
//  Question 1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "5678");

        System.out.println("Valid deposit of 8000: " + ama.deposit(8000));
        System.out.println("Invalid deposit of -50: " + ama.deposit(-50));
        System.out.println("Withdraw 100, wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("Withdraw 500, correct PIN: " + ama.withdraw(500, "1234"));
        System.out.println("Transfer 300 to Kofi: " + ama.transfer(kofi, 300, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 50, "1234"));
        System.out.println("Transfer to same wallet: " + ama.transfer(ama, 50, "1234"));
        System.out.println("Withdraw 10000, more than balance: " + ama.withdraw(10000, "1234"));
        // 800 already withdrawn, so 800 + 4500 = 5300, which is over 5000
        System.out.println("Withdraw 4500, over daily limit: " + ama.withdraw(4500, "1234"));

        System.out.println("Change PIN, wrong old PIN: " + ama.changePin("0000", "4321"));
        System.out.println("Change PIN, new PIN too short: " + ama.changePin("1234", "12"));
        System.out.println("Change PIN, valid: " + ama.changePin("1234", "4321"));
        System.out.println("Withdraw 10 with old PIN: " + ama.withdraw(10, "1234"));
        System.out.println("Withdraw 10 with new PIN: " + ama.withdraw(10, "4321"));

        try {
            new MoMoWallet("Bad Phone", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Bad PIN", "0241111111", "12a4");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid PIN caught: " + e.getMessage());
        }

        System.out.println("Ama's transactions: " + ama.getTransactionCount());
        System.out.println("Kofi's transactions: " + kofi.getTransactionCount());
        System.out.println(ama);
        System.out.println(kofi);
    }
}
