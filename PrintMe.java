public class PrintMe
{ // (c) Michael Pichler 2026
  public static void main(String[] args)
  {
    String s = """
public class PrintMe
{ // (c) Michael Pichler 2026
  public static void main(String[] args)
  {
    String s = !;  int i = s.indexOf('!');
    System.out.print(s.substring(0, i) + '"'+'"'+'"' + (char)10 + s + '"'+'"'+'"' + s.substring(i+1));
  }
}""";  int i = s.indexOf('!');
    System.out.print(s.substring(0, i) + '"'+'"'+'"' + (char)10 + s + '"'+'"'+'"' + s.substring(i+1));
  }
}