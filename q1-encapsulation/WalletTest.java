// Name: Jephate Akroma Sam
// Student ID: 22486950
// Question 1: Wallet Testing

public class WalletTest {

    public static void main(String[] args) {

        MoMoWallet wallet = new MoMoWallet("Jephate", "0241234567", "1234");

        wallet.deposit(500);

        boolean invalidDeposit = wallet.deposit(-100);

        System.out.println("Invalid deposit rejected: " + !invalidDeposit);

        boolean result = wallet.withdraw(100, "1234");

        System.out.println("Wallet created successfully.");
        System.out.println("Deposit test completed.");
        System.out.println("Withdrawal successful: " + result);

        boolean wrongPin = wallet.withdraw(50, "9999");

        System.out.println("Wrong PIN rejected: " + !wrongPin);

        boolean insufficientBalance = wallet.withdraw(1000, "1234");

        System.out.println("Insufficient balance rejected: " + !insufficientBalance);

        MoMoWallet limitWallet = new MoMoWallet("Test User", "0201234567", "5678");

        limitWallet.deposit(6000);

        boolean limitTest = limitWallet.withdraw(5100, "5678");

        System.out.println("Daily withdrawal limit enforced: " + !limitTest);

        MoMoWallet receiver = new MoMoWallet("Receiver", "0551234567", "2222");

        wallet.deposit(300);

        boolean transferResult = wallet.transfer(receiver, 100, "1234");

        System.out.println("Transfer successful: " + transferResult);

        boolean pinChanged = wallet.changePin("1234", "4321");

        System.out.println("PIN changed successfully: " + pinChanged);

        boolean wrongOldPin = wallet.changePin("9999", "1111");

        System.out.println("Wrong old PIN rejected: " + !wrongOldPin);

        boolean invalidNewPin = wallet.changePin("4321", "123");

        System.out.println("Invalid new PIN rejected: " + !invalidNewPin);

        boolean sameWalletTransfer = wallet.transfer(wallet, 50, "4321");

        System.out.println("Transfer to same wallet rejected: " + !sameWalletTransfer);

        boolean nullWalletTransfer = wallet.transfer(null, 50, "4321");

        System.out.println("Transfer to null wallet rejected: " + !nullWalletTransfer);

        try {
            MoMoWallet invalidWallet = new MoMoWallet("Test User", "12345", "1234");
            System.out.println("Invalid phone number rejected: false");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone number rejected: true");
        }

        try {
            MoMoWallet invalidPinWallet = new MoMoWallet("Test User", "0245551234", "123");
            System.out.println("Invalid PIN rejected: false");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid PIN rejected: true");
        }

        System.out.println("\n--- Sender Wallet Details ---");
        System.out.println(wallet);
        System.out.println("Owner: " + wallet.getOwnerName());
        System.out.println("Phone: " + wallet.getMaskedPhone());
        System.out.println("Balance: GHS " + wallet.getBalance());
        System.out.println("Transactions: " + wallet.getTransactionCount());

        System.out.println("\n--- Receiver Wallet Details ---");
        System.out.println(receiver);

    }

}