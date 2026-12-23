// Name: Reuben Abayateye | Student ID: 22436964 | Question 1

public class WalletTest {
    public static void main(String[] args) {
        // 1. Create two wallets
        MoMoWallet wallet1 = new MoMoWallet("ABAYATEYE REUBEN TETTEH", "0593375626", "2002");
        MoMoWallet wallet2 = new MoMoWallet("ABAYATEYE RICHMOND TEYE", "0539338656", "2020");

        // 2. Valid and invalid deposit
        System.out.println("Valid deposit (6000): " + wallet1.deposit(6000.0));
        System.out.println("Invalid deposit (-100): " + wallet1.deposit(-100.0));

        // 3. Withdrawal with wrong PIN
        System.out.println("Withdraw wrong PIN: " + wallet1.withdraw(500.0, "0000"));

        // 4. Successful withdrawal
        System.out.println("Valid withdrawal (1500): " + wallet1.withdraw(1500.0, "2002"));

        // 5. Transfer between wallets
        System.out.println("Transfer 1000 to wallet2: " + wallet1.transfer(wallet2, 1000.0, "2002"));

        // 6. Withdrawal larger than balance (wallet2 only has 1000)
        System.out.println("Withdraw larger than balance: " + wallet2.withdraw(2500.0, "2020"));

        // 7. Withdrawal that breaks daily limit (wallet1 already used 2500 today; +3000 > 5000)
        System.out.println("Withdraw over daily limit: " + wallet1.withdraw(3000.0, "2002"));

        // 8. PIN change
        System.out.println("Change PIN (wrong old PIN): " + wallet1.changePin("9999", "5678"));
        System.out.println("Change PIN (valid): " + wallet1.changePin("2002", "5678"));
        System.out.println("Withdraw with new PIN (200): " + wallet1.withdraw(200.0, "5678"));

        // 9. Invalid phone number caught
        try {
            MoMoWallet invalidWallet = new MoMoWallet("ABAYATEYE KWESI", "s241234567", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone: " + e.getMessage());
        }

        // 10. Print both wallets at the end
        System.out.println("\nFinal Wallets");
        System.out.println(wallet1 + " | Transactions: " + wallet1.getTransactionCount());
        System.out.println(wallet2 + " | Transactions: " + wallet2.getTransactionCount());
    }
}