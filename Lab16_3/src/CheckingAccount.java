class CheckingAccount extends Account{
    CheckingAccount(double amount){
        super("checking", amount);
    }
    void withdraw(double amount) {
        setAmount(getAmount() - amount);

    }
    @Override
    public void computeInterest() {
        double interest = amount * 0.005;
        amount += interest;
    }
}

