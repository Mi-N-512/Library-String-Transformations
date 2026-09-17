/*
Contributor
 */
package StringToolS;

/**
 *
 * @author Contributor
 */
public class StringToolS {

    static final String VOWELS = "aeiouAEIOU";

    public static int countWords(String str) {
        String temp = " " + str;
        int numWords = 0;
        char prev, curr;
        for (int loop = 1; loop <= temp.length() - 1; loop++) {
            prev = temp.charAt(loop - 1);
            curr = temp.charAt(loop);
            if (Character.isLetter(prev) == false && Character.isLetter(curr) == true) {
                numWords++;
            }
        }
        return numWords;
    }

    public static String firstCaps(String str) {
        String temp = " " + str;
        temp = temp.toLowerCase();
        String newStr = "";
        char prev, curr;
        for (int loop = 1; loop <= temp.length() - 1; loop++) {
            prev = temp.charAt(loop - 1);
            curr = temp.charAt(loop);
            if (Character.isLetter(prev) == false && Character.isLetter(curr) == true) {
                newStr = newStr + Character.toUpperCase(curr);
            } else {
                newStr = newStr + curr;
            }
        }
        return newStr;
    }

    public static String removeVowels(String str) {
        String temp = " " + str;
        temp = temp.toLowerCase();
        String newStr = "";
        char prev, curr;
        for (int i = 1; i <= temp.length() - 1; i++) {
            prev = temp.charAt(i - 1);
            curr = temp.charAt(i);
            if (Character.isLetter(prev) == false && VOWELS.indexOf(temp.charAt(i)) >= 0 || VOWELS.indexOf(temp.charAt(i)) == -1) {
                newStr = newStr + temp.charAt(i);
            } // endif
        } //endfor
        return newStr;
    }

    public static String pigLatin(String str) {
        String singleWord, temp = " " + str + " ";
        int begin = 0;
        temp = temp.toLowerCase();
        String pigStr = " ";
        char prev, curr;
        for (int loop = 1; loop <= temp.length() - 1; loop++) {
            prev = temp.charAt(loop - 1);
            curr = temp.charAt(loop);
            if (Character.isLetter(prev) == false && Character.isLetter(curr) == true) {
                begin = loop;
            }
            if (Character.isLetter(prev) == true && Character.isLetter(curr) == false) {
                singleWord = temp.substring(begin, loop);
                pigStr = pigStr + encodeWord(singleWord) + " ";
            }
        } //endfor
        return pigStr;
    }

    private static String encodeWord(String w) {
        if (VOWELS.indexOf(w.charAt(0)) == -1) //if the first letter is not a vowel
        {
            w = w.substring(1) + w.charAt(0);  //move the consonant to the end of the word
        }
        w = w + "ay";
        return w;
    }

    public static boolean validString(String str, String invalidChars) {
        boolean check = true;
        int i = 0;
        while (i <= str.length() - 1) {
            if (invalidChars.indexOf(str.charAt(i)) >= 0) {
                return false;
            }
            i++;
        }
        return check;

    }

    public StringToolS(String str) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
}
