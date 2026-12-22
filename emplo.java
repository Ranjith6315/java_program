class employe{
    String name = "raja";
    String Emp_ID="25bgas";
    int salary=25000;
    void displaydetails(){  
      System.out.println("Employee name:"+name);
      System.out.println("Employee id:"+Emp_ID);
      System.out.println("Employee salary:"+salary);
    }
}

    class developer extends employe{

    }
    class manager extends developer{

    }
  public class emplo{
    public static void main (String[]args){
        developer d= new developer() ;
        manager m= new manager();
        d.displaydetails();
        m.displaydetails();
    }
  }

 
