import java.util.*;

class arraylst{
    public static void main(String args[]){

        ArrayList al=new ArrayList();
        al.add(56);
        al.add("fnj"); //heterogenus data can be stored in arraylist
        al.add(true);
        al.add(45.6f);
        System.out.print(al);
        System.out.println();
        ArrayList al2=new ArrayList();
        al2.add(20);
        al2.add(30);
        al2.add(40);

        
        //adding al2 in al
        al.addAll(al2);
        System.out.println(al);
        System.out.println();
        //if u want to insert al2 on any perticular position on al
        al.addAll(2,al2);
        System.out.println(al);
        //sublist from an array
        System.out.println(al.subList(0,2));
        //get an elemnt from array
        System.out.println(al.get(2));
        //to know index of element
        System.out.println(al.indexOf(10));
        //removing elemnt
        al.remove(2);
        System.out.println(al);
        al.add(2,20);
        //removing elemt using element rather than index
        al.remove(new Integer(20));
        System.out.println(al);
        //if 2 array present and second array contain some same elemts we can remove those elemnts from first array using removeAll() method 
        ArrayList b=new ArrayList();
        b.add(20);
        b.add(30);  
        al.removeAll(b);
        System.out.println(al);
        //size of arraylist i.e = elements present in arraylist
        System.out.println(al.size());
        //we know defaultly arraylist has conytainer of 10 if if we use only 5 6 or 2 its size rremains 10 so to make it memory 
        //efficient we can use trimToSize() method which will remove extra space and make it memory efficient
        al.trimToSize();
        //true or false based on if an array contains the element
        System.out.println(al.contains(20));


    }
}
