public class oops {
    public static void main(String[] args){
       parent p1 = new parent();
       child c1 = new child();

       p1.func();
       p1.func(10);
       c1.func(20);
    }
}
class parent{

    public void func(){
        System.out.println("parent func");
    }
    public void func(int a){
        System.out.println("overload" + a);
    }
}
class child extends parent{
    public void func(int a){
        System.out.println("Overiding" + a);
    }
}


 
