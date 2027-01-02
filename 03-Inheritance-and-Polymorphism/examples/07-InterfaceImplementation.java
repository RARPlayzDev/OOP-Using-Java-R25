interface PaymentMethod
{
    void pay(double amount);
}

class CardPayment implements PaymentMethod
{
    @Override
    public void pay(double amount)
    {
        System.out.println("Paid " + amount + " by card");
    }
}

class WalletPayment implements PaymentMethod
{
    @Override
    public void pay(double amount)
    {
        System.out.println("Paid " + amount + " by wallet");
    }
}

class InterfaceImplementation
{
    public static void main(String[] args)
    {
        PaymentMethod card = new CardPayment();
        PaymentMethod wallet = new WalletPayment();

        card.pay(1200);
        wallet.pay(850);
    }
}
