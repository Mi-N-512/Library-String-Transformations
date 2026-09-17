/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package myClasses;

/**
 *
 * @author Contributor
 */
public class StringToolsNS {

    static final String VOWELS = "aeiouAEIOU";

    private String str;

    public StringToolsNS(String s) {
        str = s;
    }

    public void setStr(String s) {
        str = s;
    }

    public String getStr() {
        return str;
    }

    public String toString() {
        return "The string is " + str;
    }

    public int countWords() {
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

    public void firstCaps() {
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
        str = newStr;
    }

    public void removeVowels() {
        String temp = " " + str;
        String newStr = "";
        char prev, curr;
        for (int i = 1; i <= temp.length() - 1; i++) {
            prev = temp.charAt(i - 1);
            curr = temp.charAt(i);
            if (Character.isLetter(prev) == false && VOWELS.indexOf(temp.charAt(i)) >= 0 || VOWELS.indexOf(temp.charAt(i)) == -1) {
                newStr = newStr + temp.charAt(i);
            } // endif
        } //endfor
        str = newStr;
    }

    public boolean validString(String invalidChars) // Ex 2 No 3
    {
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

    public void pigLatin() {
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
        str = pigStr;
    }

    private String encodeWord(String w) {
        if (VOWELS.indexOf(w.charAt(0)) == -1) //if the first letter is not a vowel
        {
            w = w.substring(1) + w.charAt(0);  //move the consonant to the end of the word
        }
        w = w + "ay";
        return w;
    }

    public void reverseWords() //Ex 3 No 1
    {
        String singleWord, temp = " " + str + " ";
        int begin = 0;
        temp = temp.toLowerCase();
        String revStr = " ";
        char prev, curr;
        for (int loop = 1; loop <= temp.length() - 1; loop++) {
            prev = temp.charAt(loop - 1);
            curr = temp.charAt(loop);
            if (Character.isLetter(prev) == false && Character.isLetter(curr) == true) {
                begin = loop;
            }
            if (Character.isLetter(prev) == true && Character.isLetter(curr) == false) {
                singleWord = temp.substring(begin, loop);
                revStr = revStr + reverseOneWord(singleWord) + " ";
            }
        } //endfor
        str = revStr;
        
      /*  String orginalWord = JOptionPane.showInputDialog("Enter a word");;
        String reversedWord = "";
        for (int i = orginalWord.length() - 1; i >= 0; i--) {
            reversedWord = reversedWord + orginalWord.charAt(i);
        }        
        System.out.println("original word " + orginalWord);
        System.out.println("Reversed word " + reversedWord);
        }*/
    }

    private String reverseOneWord(String w) //Ex 3 No 1
    {
        String temp = "";
        for (int i = w.length() - 1; i >= 0; i--) {
            temp = temp + w.charAt(i);
        }
        return temp;
    }

    public int convertHexToDec(String hex) //Ex 3 No 2
    {
        if (checkHex(hex)) {
            String hexString = "#A10#B11#C12#D13#E14#F15";
            double total = 0;
            int value, pos;
            String numSt = "";

            for (int i = hex.length() - 1; i >= 0; i--) {
                pos = hexString.indexOf("#" + hex.charAt(i));
                if (pos >= 0) {
                    numSt = hexString.substring(pos + 2, pos + 4);
                } else {
                    numSt = "" + hex.charAt(i);
                }
                value = Integer.parseInt(numSt);
                total = total + value * Math.pow(16, hex.length() - 1 - i);
            }
            return (int) total;
        } else {
            return -1;  // Negative number = invalid input
        }

    }

    private boolean checkHex(String hex) // Ex 3 No 2
    {
        String validChars = "0123456789ABCDEF";
        boolean check = true;
        int i = 0;
        while (i <= hex.length() - 1) {
            if (validChars.indexOf(hex.charAt(i)) < 0) {
                return false;
            }
            i++;
        }
        return check;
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

}
