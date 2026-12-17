public class student {
  String name;
 static void displayplace(){
    System.out.println("list of  erode college ");
 }
 void displayname(){
    System.out.println("enter name of college:"+ name);
 }
    public static void main (String[] args){
        student.displayplace();
        student m1 = new student();
        m1.name = " kongu college ";
        m1.displayname();
        student m2 = new student();
        m2.name = "bannari amman college";
        m2.displayname();
         student m3 = new student();
        m3.name = "Nandha college";
        m3.displayname();
         student m4 = new student();
        m4.name = "Vellalar college";
        m4.displayname();
    }
 

    
}
