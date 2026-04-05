public class BankService {
    
    public double convert(double amount, double rate) {
        if (rate <= 0) {
            throw new IllegalArgumentException("Exchange rate must be positive!");
        }
        return amount * rate;
    }
}