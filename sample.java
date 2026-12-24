interface stud{
    void studying();
}
interface em_person{
    void working();
}
class PERSON implements stud,em_person{
    public void studying(){
        System.out.println("students are studying");
    }
    public void working(){
        System.out.println("employee are working");
    }
}
public class sample {
    public static void main(String[]args){
        PERSON o =new PERSON();
        o.studying();
        o.working();
    }
    
}
