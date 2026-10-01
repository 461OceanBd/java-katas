package fr.rmrtechs.kata.string.licencekeyformatting;

class Solution {
    public String licenseKeyFormatting(String s, int k) {
        String stringWithoutDash = s.replace("-", "").toUpperCase();
        int charNumber = stringWithoutDash.length();
        int firstPartNumber = charNumber % k;

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < firstPartNumber; i++) {
            result.append(stringWithoutDash.charAt(i));
        }

        if (firstPartNumber != 0 && firstPartNumber < charNumber) {
            result.append("-");
        }

        for (int i = 0; i < charNumber - firstPartNumber; i++) {
            if (i > 0 && i % k == 0) {
                result.append("-");
            }
            result.append(stringWithoutDash.charAt(i + firstPartNumber));
        }
        return result.toString();
    }

    public String licenseKeyFormattingEasier(String s, int k) {
        String cleaned = s.replace("-", "").toUpperCase();
        StringBuilder result = new StringBuilder();

        int count = 0;

        for (int i = cleaned.length() - 1; i >= 0; i--) {
            if (count == k) {
                result.append("-");
                count = 0;
            }

            result.append(cleaned.charAt(i));
            count++;
        }

        return result.reverse().toString();
    }
}
