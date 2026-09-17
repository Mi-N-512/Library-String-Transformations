/*
Contributor
 */
package teststringtools;

import javax.swing.*;
import StringToolS.StringToolS;

/**
 *
 * @author Contributor
 */
public class TestStringToolS {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        {

            String str = JOptionPane.showInputDialog("Enter a string");
            // StringToolS stns = new StringToolS(str);
            System.out.println("The number of words in the string is " + StringToolS.countWords(str));
            System.out.println("The string in first caps is " + StringToolS.firstCaps(str));
            System.out.println("The string with no vowels is " + StringToolS.removeVowels(str));
            System.out.println("The string in pig latin is " + StringToolS.pigLatin(str));
            System.out.println("The string has no punctuation is " + StringToolS.validString(str, "!?,."));
            //    System.out.println("The string with words reversed is " + StringToolS.reverseWords(str));
            //      System.out.println("The converted hexadecimal F2C4 to decimal is: " + StringToolS.convertHexToDec("F2C4"));
        }
    }

}
