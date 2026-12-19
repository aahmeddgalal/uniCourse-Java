public class Stringbuilder {
  public static void main(String[] args) {
    StringBuilder sb = new StringBuilder("I like cats");
    sb.insert(7, "black ");
    sb.replace(13, 17, "dogs");
    sb.delete(7, 13);
    System.out.println(sb);
    sb.reverse();

    String sentence = sb.toString();
    System.out.println(sentence.toUpperCase());
  }
}
