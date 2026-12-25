package Collection.list;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Demo30 {
    static void main() {


        List<Integer>list=new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        //While iterating it during the fail fast approach

          for (Integer integer:list){
              list.remove(2);
              System.out.println(list);

          }



    }
}
