class Solution {
    public boolean isPalindrome(String s) {
        String clean = "";
        for(int i =0;i<s.length();i++){
            if(Character.isLetterOrDigit(s.charAt(i))){
                clean += Character.toLowerCase(s.charAt(i));
            }
        }
        String reverse = "";
        for(int i =s.length()-1;i>=0;i--){
            if(Character.isLetterOrDigit(s.charAt(i))){
                reverse += Character.toLowerCase(s.charAt(i));
            }
        }
        return reverse.equals(clean);
    }
}