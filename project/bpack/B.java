package bpack;
import apack.A;
public class B extends A{
    public B(){
        super(10,20,30);
    }
    public void display(){
        System.out.println("Public Variable: "+pubVar);
        System.out.println("Protected Variable: "+protVar);
    }
}
