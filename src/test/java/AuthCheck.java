import com.banking.services.BankService;
import com.banking.exceptions.AccountNotFoundException;

public class AuthCheck {
    public static void main(String[] args) throws Exception {
        BankService bank = new BankService();
        bank.registerCustomer("Test", "42", "test-only");
        try {
            bank.registerCustomer("Other", "42", "replacement");
            throw new AssertionError("Duplicate accepted");
        } catch (IllegalArgumentException expected) { }
        try {
            bank.login("42", "replacement");
            throw new AssertionError("Wrong password accepted");
        } catch (AccountNotFoundException expected) { }
        bank.login("42", "test-only");
    }
}
