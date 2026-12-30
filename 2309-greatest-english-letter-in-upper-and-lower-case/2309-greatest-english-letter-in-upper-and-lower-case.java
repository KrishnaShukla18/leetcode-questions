class Solution {
    public String greatestLetter(String s) {
        String ans ="";
        for (char ch ='Z';ch >='A';ch--) {
            if (s.indexOf(ch)!=-1 &&s.indexOf(ch+32)!=-1) {
                ans +=ch;
                break;
            }
        }
        return ans;
    }
}