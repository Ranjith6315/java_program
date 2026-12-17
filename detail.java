  public class detail {
   int mark;
    String name;
    String roll_number;  
  void student(){
    System.out.println("Student name:"+ name);
    System.out.println("Student roll_number:"+ roll_number);
    System.out.println("Student mark:"+ mark);


 }
 public static void main(String[]args){
    detail s1=new detail ();
    s1.name="raja";
    s1.roll_number="7107ad";
    s1.mark=91;
    s1.student();


 }
}