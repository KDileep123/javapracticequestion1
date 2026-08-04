
class Box {
   double width;
   double height;
   double depth;
   Box(double width, double height, double depth) {
       this.width = width;
       this.height = height;
       this.depth = depth;
   }
   double Volume() {
       return width * height * depth;
   }
}
public class BoxDemo {
   public static void main(String[] args) {
       Box box = new Box(10, 5, 4);
       System.out.println("Width: " + box.width);
       System.out.println("Height: " + box.height);
       System.out.println("Depth: " + box.depth);
       System.out.println("Volume of Box: " + box.Volume());
   }
}

