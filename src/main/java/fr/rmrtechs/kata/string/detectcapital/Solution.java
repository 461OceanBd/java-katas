package fr.rmrtechs.kata.string.detectcapital;

class Solution {
    public boolean detectCapitalUse(String word) {

        char[] chars = word.toCharArray();

        if (chars.length == 1) return true;

        boolean firstLetterCapital = Character.isUpperCase(chars[0]);
        boolean allLettersCapital = Character.isUpperCase(chars[1]);

        boolean capitalWord = firstLetterCapital && allLettersCapital;
        boolean firstWord = firstLetterCapital && !allLettersCapital;
        boolean normalWord = !firstLetterCapital && !allLettersCapital;

        for (int i = 2; i < chars.length; i++) {
            if (capitalWord && !Character.isUpperCase(chars[i])) {
                return false;
            }
            if ((firstWord || normalWord) && Character.isUpperCase(chars[i])) {
                return false;
            }
        }
        return true;
    }

    public boolean detectCapitalUseBetter(String word) {
        char[] chars = word.toCharArray();

        if (chars.length <= 1) {
            return true;
        }

        boolean firstCapital = Character.isUpperCase(chars[0]);
        boolean secondCapital = Character.isUpperCase(chars[1]);

        for (int i = 2; i < chars.length; i++) {
            boolean currentCapital = Character.isUpperCase(chars[i]);

            if (secondCapital != currentCapital) {
                return false;
            }
        }

        return firstCapital || !secondCapital;
    }
}
