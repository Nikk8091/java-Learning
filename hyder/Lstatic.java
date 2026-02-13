package hyder;
class Stationary{
static int id =323489;
public static void showItems(){
    System.out.println("we sell books as well as pen, pencil etc");

}
    
}
public class Lstatic extends Stationary{
    public static void showItems(){
        System.out.println("Static method is ovrrided");
    }
    public void show(){
        showItems();
    }

    public static void main(String[] args){
Lstatic obj = new Lstatic();
obj.show();

    }
}
