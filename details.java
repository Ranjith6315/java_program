public class details {
    private int salary =30000;
    int age =20;
    protected String  dept ="IT";
    public String name ="XYZ";
    public void displayDetails(){
        System.out.println(name);
        System.out.println(age);
        System.out.println(salary);
        System.out.println(dept);


    }
        public static void main(String[]args){
            details s1 = new details();
            s1.displayDetails();
            s1.salary = 31000;

            System.out.println("Name:"+s1.name);
            System.out.println("Age:"+s1.age);
            System.out.println("salary:"+s1.salary);
            System.out.println("Dept:"+s1.dept);


        }
 }
    
