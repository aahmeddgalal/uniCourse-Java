public class FunctionOverloading {

  static int addition(int x, int y) {
    return x + y;
  }

  static double addition(double x, double y) {
    return x + y;
  }

  public static void main(String[] args) {
    System.out.println("Welcome to your Programme, by your fav Galileo");
    System.out.println(addition(6, 8));
    // openCode
    System.out.println(addition(4.3, 5.8));
  }
}