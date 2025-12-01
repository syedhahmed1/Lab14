package org.example;

import java.util.*;
import java.util.Scanner;
public class ParenMatch
{
    public static void main (String[] args)
    {
        Stack s = new Stack();
        String line; // the string of characters to be checked
        Scanner scan = new Scanner(System.in);
        System.out.println ("\nParenthesis Matching");
        System.out.print ("Enter a parenthesized expression: ");
        line = scan.nextLine();
// loop to process the line one character at a time
        int index=0;
        for (int i=0; i<line.length();i++){
            char x = line.charAt(i);

            if (x=='(') { //dummy value
                s.push('(');
            } else if (x == ')'){
                if (s.isEmpty()) {
                    index = i;
                    break;
                }
                else {
                    s.pop();
                }
            }
        }

// print the results
        if (!s.isEmpty())
            if (index ==0){
                System.out.println("Error");
            } else if (index !=0){
                System.out.println("Error");
            }else {
                System.out.println("No error");
            }
    }
}