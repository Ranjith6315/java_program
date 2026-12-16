public class Stringbuilder {
    public static void main(String[]args){
        StringBuilder sb = new StringBuilder("hello");
        sb.insert(2,"xx");
        System.out.println(sb);
        sb.append("world");
        System.out.println(sb);
        sb.delete(2,6);
        System.out.println(sb);
        sb.deleteCharAt(1);
        System.out.println(sb);
         sb.deleteCharAt(1);
        System.out.println(sb);
        sb.replace(1,1,"ello");
        System.out.println(sb);
        sb.reverse();
        System.out.println(sb);
        System.out.println(sb.length());
        int s1 = sb.capacity();
        System.out.println(s1);
        System.out.println(sb.charAt(2));
        sb.setCharAt(2,'d');
        System.out.println(sb);

    }
    
}
