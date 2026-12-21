public class bankaccount {
    private  double balance;
    public void deposit(double amount){
        if(amount > 0){
            balance = balance+amount;
            System.out.println("Amount depositied:"+amount);
        }
        else{
            System.out.println("Invalid deposit amount");
        }
    }
    public void withdraw(double amount){
        if(amount >0 && amount<=balance){
            balance = balance-amount;
            System.out.println("Amount withdrawl:"+amount);
        }
        else{
            System.out.println("Invalid withdrawl amount");
        }

    }
    public void checkbalance(){
        System.out.println("curent balance:"+balance);
    }
    public static void main(String[]args){
        bankaccount s1=new bankaccount();
        s1.deposit(50000);
        s1.withdraw(2000);
        s1.checkbalance();
    }
    
}
