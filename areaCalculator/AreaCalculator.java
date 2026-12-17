package areaCalculator;

public class AreaCalculator {

    public static float calculate(Square square){

        return square.getA()*square.getA();
    }

    public static float calculate(Triangle triangle){
        int s = (triangle.getA()+triangle.getB()+triangle.getC())/2;
        //s(s-a)(s-b)(s-c)

        return (float)Math.sqrt(s*(s-triangle.getA())*(s-triangle.getB())*(s-triangle.getC()));
    }

    public static float calculate(Circle circle){
        return  (float)3.14*(circle.getRadius()*circle.getRadius());
    }
}


