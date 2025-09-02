public class B extends A{
   public static void main(String[] args){
       A obj = new A();//because of inhereting we get all methods of parent class can access by creating object
       obj.display();
   }
}
