 class calculator {
    int add(int a,int b){
        return a+b;
    }
     int add(int a,int b,int c){
        return a+b+c;
    }
     double add(double a,double b){
        return a+b;
    }
     double add(int a,double b){
        return a+b;
    }
     double add(double b,int a){
        return b + a;
    }
    public static void main(String[]args){
        calculator s=new calculator();
        System.out.println(s.add(10,20));
        System.out.println(s.add(10.5,2));
    }
    
}

