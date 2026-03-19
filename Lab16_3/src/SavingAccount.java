class SavingAccount extends Account {
    SavingAccount(double amount) {
        super("savings", amount);
    }
    @Override
    public void computeInterest(){
        double interest = amount * 0.01;
        amount += interest;
    }
}

