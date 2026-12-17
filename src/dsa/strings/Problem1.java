package dsa.strings;

public class Problem1 {
    static void main() {
        Integer a=127;
        Integer b=127;
        Integer c=128;
        Integer d=128;
        System.out.println(a==b);//// It  not create a new obj check from the cache 127 :values is -127 to -128
        System.out.println(c.equals(d));//In this case the new obj is created :

    }
}

//Java record is the java 17 feature help us to reduce the boilerplate code