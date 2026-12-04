package memory;

public class NullPointer {

     String name;
     int  age;

    public NullPointer(String name, int  age) {
        this.name = name;
        this.age = age;
    }



}
 class Demo{
     static void main() {
         NullPointer nullPointer=new NullPointer("Aditya",20);
         nullPointer=null;
         System.out.println(nullPointer);
     }
 }
