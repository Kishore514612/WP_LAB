package ex1;
import java.util.*;

 class Rectangle{
    int length;
    int breadth;
    int obj_id;

    Rectangle(int l, int b){
        this.length = l;
        this.breadth = b;
        this.obj_id = S_no;
        S_no++;
    }

    int area(){
        return length*breadth;
    }
    int perimeter(){
        return 2*(length+breadth);
    }
}

 class Triangle{
    int obj_id;
    int length;
    int height;
    int a,b,c;

    Triangle(int a, int b,int c,int l,int h){
        this.a = a;
        this.b = b;
        this.c = c;
        this.length = l;
        this.height = h;
        this.obj_id = S_no;
        S_no++;
    }

    void area(){
        System.out.println("Area: " +(length*height)/2);
    }

    void perimeter(){
        System.out.println(a+b+c);
    }
}

public class Shapes{
    public static int S_no = 0;
    int obj_id;
    
    Shapes(){
        this.obj_id = S_no;
        S_no++; 
    }

    public static void main(String[] args){
        Circle c1 = new Circle(5.0);
        Rectangle r1 = new Rectangle(4,5);
        Triangle t1 = new Triangle(3,4,5,3,4);

        System.out.println("Circle area:"+c1.area());
        System.out.println("Circle peerimeter: " + c1.perimeter());
        t1.area();
        t1.perimeter();
        System.out.println("Rectangle Area: " + r1.area());
        System.out.println("Rectangle Perimeter: " + r1.perimeter());
    }
}