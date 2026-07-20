package cir;
import ex1.Shapes;
import java.util.*;

class Circle extends Shapes{
    double radius;
    int obj_id;

    Circle(double r){
        this.radius = r;
        this.obj_id = S_no;
        S_no++;
    }

    double area(){
        return 3.14*radius*radius;
    }

    double perimeter(){
        return 2* 3.14* radius;
    }
}