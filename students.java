 class students{
    String name;
 }
static void changeName(student s) {
    s.name = "xyz";
    
}
public static void main(String []args){
    student s1 =new student();
    s1.name ="ABC";
    System.out.println("before name:"+s1.name);
    changeName(s1);
    System.out.println("after name:"+s1.name);

}
