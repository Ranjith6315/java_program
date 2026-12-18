  public class variable  {
    String department;
    String name;
    String roll_number;  
  void employee(){
    System.out.println("employee name:"+ name);
    System.out.println("employee roll_number:"+ roll_number);
    System.out.println("employee department:"+ department);


 }
 public static void main(String[]args){
    variable s1=new variable ();
    s1.name="raja";
    s1.roll_number="7107ad";
    s1.department="account";
    s1.employee();


 }
}