/*
Program has no errors 
gives errors (unsure)
 */
package capsandvowles;

import javax.swing.*;
import myClasses.StringToolsNS;

/**
 *
 * @author Contributor
 */
public class CapsAndVowles {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String str = JOptionPane.showInputDialog("Enter a string");
        StringToolsNS stns = new StringToolsNS(str);
        System.out.println("The orginal string is: " + stns.getStr());
        stns.firstCaps();
        System.out.println("The string in first caps is: " + stns.getStr());
        stns.removeVowels();
        System.out.println("The string in with vowels removed is: " + stns.getStr());
    }
}
