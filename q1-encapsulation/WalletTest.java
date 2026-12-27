// Name: Daniel Darko
// Student ID: 22459564
// Question 1: Test - MoMoWallet
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kwame = new MoMoWallet("Kwame Asante", "0207654321", "5678");
        System.out.println("Deposit 500: " + ama.deposit(500));
        System.out.println("Deposit -100: " + ama.deposit(-100));
        System.out.println("Withdraw 100 wrong PIN: " + ama.withdraw(100, "9999"));
        System.out.println("Withdraw 100 correct PIN: " + ama.withdraw(100, "1234"));
        System.out.println("Transfer 100 to Kwame: " + ama.transfer(kwame, 100, "1234"));
        System.out.println("Withdraw 500 too large: " + ama.withdraw(500, "1234"));
        System.out.println("Deposit 10000: " + ama.deposit(10000));
        System.out.println("Withdraw 4900: " + ama.withdraw(4900, "1234"));
        System.out.println("Change PIN: " + ama.changePin("1234", "4321"));
        try {
            MoMoWallet bad = new MoMoWallet("Test", "123", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        System.out.println(ama);
        System.out.println(kwame);
    }
}