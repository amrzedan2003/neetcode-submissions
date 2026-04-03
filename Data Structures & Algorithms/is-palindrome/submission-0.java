class Solution {
    public boolean isPalindrome(String s) {
        if (s == null || s.trim().isEmpty()) return true;
        
        String stringAfterProcess = s.toLowerCase().replaceAll("[^a-z0-9]", "");

        String reverseString = new StringBuilder(stringAfterProcess).reverse().toString();
        
        return stringAfterProcess.equals(reverseString);
    }
}
