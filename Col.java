// import java.util.ArrayList;
// import java.util.HashSet;
   import java.util.Collection;
import java.util.Iterator;
// import java.util.List;
// import java.util.Set;
import java.util.TreeSet;
public class Col {
   public  static void main(String[] args) {
// Collection <Integer>a = new ArrayList<Integer>();
// List <Integer> a= new ArrayList<Integer>();
Collection <Integer> a=new TreeSet<Integer>();
a.add(10);
a.add(30);
a.add(30);
a.add(40);
 Iterator <Integer> values =a.iterator();
 while(values.hasNext()){
 System.out.println(values.next());
 }

// System.out.println(a.get(1));
// System.out.println(a.indexOf(30));
//   for(int n: a) 
//    {  

// System.out.println(n);
//    }                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  
   }
}
 