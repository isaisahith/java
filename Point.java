public class Point {
    private int x;
    private int y;

    public Point(int x, int y){
        this.x =x;
        this.y =y;
    }

    public double calculateFromOrigin(){
        return Math.sqrt(this.x*this.x + this.y*this.y);
    }

    public double calculateDistanceFromPoint(Point p){
        // x1 is this (current object)
        // x2 is p
        return Math.sqrt((p.getX()-this.x)*(p.getX()-this.x) + (p.getY()-this.y)*(p.getY()-this.y));
    }


    public int getX(){
        return this.x;
    }

    public void setX(int x){
        this.x =x;
    }

    public int getY(){
        return this.y;
    }

    public void setY(){
        this.y = y;
    }
}
