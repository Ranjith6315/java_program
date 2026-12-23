abstract class online{
    String mode;
    online(String mode){
        this.mode=mode;
    }
    abstract void payment();

}
class UPIpayment extends online{
    UPIpayment(){
        super("UPIpayment");
    }
    @Override
    void payment(){
        System.out.println("payment mode is UPI");
         System.out.println("Transaction is processing");
          System.out.println("UPI payment is successfully transacted");
    }

}
class Creditcard extends online{
    Creditcard(){
        super("creditcard");
    }
    @Override
    void payment(){
        System.out.println("payment mode is credit card ");
        System.out.println("Transaction is processing");
          System.out.println("Creditcard payment is successfully transacted");
    }
}
class NetBanking extends online{
    NetBanking(){
        super("NetBanking");
    }
    void payment(){
        System.out.println("payment mode is netbanking");
        System.out.println("Transaction is processing");
          System.out.println("NetBanking payment is successfully transacted");
    }
}
public class Pay {
    public static void main(String[]args){
        UPIpayment u=new UPIpayment();
        Creditcard c=new Creditcard();
        NetBanking n=new NetBanking();
        u.payment();
        System.out.println();
        c.payment();
        System.out.println();
        n.payment();
        System.out.println();
    }
    
}
