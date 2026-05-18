package presentation;

import model.Circle;
import model.Drawable;
import model.Shape;

import model.Rectangle;

public class main_shape {
    static void main() {
        Shape[] shapes = new Shape[2];
        shapes[0] = new Circle("Hình tròn",5.0);
        shapes[1] = new Rectangle("Hình chữ nhật", 5.0, 4.0);
        for(Shape shape : shapes){
            shape.displayInfo();
            System.out.println("Chu vi: " + shape.getPerimeter());
            System.out.println("Diện tích: " + shape.getArea());
            if(shape instanceof Drawable){
                ((Drawable) shape).draw();
            }
            System.out.println("------------------------------------");
        }
    }
}
