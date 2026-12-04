package Collection.Map;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    static void main() {
        List<Integer> cart=new ArrayList<>();

         cart.add(1);
         cart.add(2);
         cart.add(3);
         cart.remove(2);
        System.out.println(cart);
    }


}


//The primary difference is that Arrays.asList() returns a fixed-size list backed by the original array,
// whereas new ArrayList<>() creates an independent, dynamically resizable list.