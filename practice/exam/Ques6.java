/*
* Java program that accepts a sentence and performs the following operations: 
? count its characters, 
? extract a selected word, 
? locate a given character, and 
? compare it with another sentence. 
 */


package practice.exam;

public class Ques6 {
    public static void main(String[] args) {
        String sentence =  "Hello World";

        // count characters
        System.out.println(sentence.length());
        // extract "World"
        System.out.println(sentence.substring(6, 11));
        // locate 'e' in sentence
        System.out.println(sentence.indexOf('e'));
        // comparing sentence to "hello world"
        System.out.println(sentence.compareTo("hello world"));
    }
}
