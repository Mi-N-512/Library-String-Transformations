/*Contributor 
Program has no errors but runs how ever the change
string name is in red i am un sure of this error
 */
package changestring;

import javax.swing.JOptionPane;
import  myClasses.StringToolsNS;
/**
 *
 * @author Contributor
 */
public class ChangeString {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String str = JOptionPane.showInputDialog("Enter a string");
        StringToolsNS stns = new StringToolsNS (str);

        int opt = 0;
        do {
            opt = Integer.parseInt(JOptionPane.showInputDialog("Input a choice \n1. Convert to upper case \n2. Convert to lower case \n3. Change to First Capslk \n4. Exit"));

            switch (opt) {
                case 1:
                    str = str.toUpperCase();
                    break;
                case 2:
                    str = str.toLowerCase();
                    break;
                case 3: {
                    stns.firstCaps();
                    str = stns.getStr();
                }
                break;
            }
            System.out.println("The new string is: " + str);
        } while (opt != 4);
        System.out.println("There are " + stns.countWords() + " words in the string");
    }

}
