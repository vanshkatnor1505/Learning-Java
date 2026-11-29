/*
* Java program that reads a line of text, 
? removes extra occurrences of a specified character, 
? changes the text to lowercase, 
? inserts a word at a given position and 
? appends a suffix using StringBuffer. 
*/


package practice.exam;

public class Ques7 {
  public static void main(String[] args) {
    StringBuffer sb = new StringBuffer("Vansh is Gud Boyjj");

    // removing extra "jj"

    for (int i = 0; i < sb.length(); i++) {
        if (sb.charAt(i) == 'j') {
            sb.deleteCharAt(i);
            i--;
        }

    }
    System.out.println(sb);

    String a = sb.toString().toLowerCase();
    System.out.println(a);

    sb.insert(8, " a very");
    System.out.println(sb);

    sb.append(" !!!");
    System.out.println(sb);
    

  }  
}
