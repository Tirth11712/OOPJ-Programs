class Point {
    private int x;
    private int y;

    public Point() {
        x = 5;
        y = 5;
    }
    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }
    public Point(Point p) {
        this.x = p.x;
        this.y = p.y;
    }
    public void display() {
        System.out.println("Point Coordinates: (" + x + ", " + y + ")");
    }
}

class P2_3 {
    public static void main(String[] args) {

        Point p1 = new Point();
        p1.display();

        Point p2 = new Point(10, 20);
        p2.display();

        Point p3 = new Point(p2);
        p3.display();
    }
}
