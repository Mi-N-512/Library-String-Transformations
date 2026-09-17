/*
 Contributor
 */
package testreverse;
import javax.swing.*;
import myClasses.StringToolsNS;
/**
 *
 * @author Contributor
 */
public class TestReverse {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
         String str = JOptionPane.showInputDialog("Enter a string");
         StringToolsNS stns = new StringToolsNS(str);
         stns.reverseWords();
         System.out.println("The string reversed is: " + stns.getStr());
    }
    
}
