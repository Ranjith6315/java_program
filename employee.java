public class employee {
    String department;
    String name;
    String roll_number;  
    int salary;

    employee(String n,int m,String i,String k){
        department =n;
        salary = m;
        roll_number=i;
        name = k;
    }

  void display(){
    System.out.println("employee name:"+ name);
    System.out.println("employee roll_number:"+ roll_number);
    System.out.println("employee department:"+ department);
    System.out.println("employee salary:"+salary);


 }
 public static void main(String[]args){
    employee s1=new employee ("account",25000,"25cu02","Raja");
    s1.display();
    
}
}
