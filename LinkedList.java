import java.util.*;
class demolinked{
    public static void main(String [] args){
        LinkedList ln=new LinkedList();
        ln.add(10);
        ln.add(20.5);
        ln.add("rakesh");
        ln.add(0,1);
        //ln.addFirst(100);
        ln.addLast(200);
        System.out.println(ln.getFirst());
        System.out.println(ln.getLast());
        System.out.println(ln.peekFirst());
        System.out.println(ln.peekLast());
        System.out.println(ln.pollFirst());
        //poll gives first element in list and delites in list 
        System.out.println(ln);
    }

}