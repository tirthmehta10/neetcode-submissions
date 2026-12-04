class Solution {
    public boolean isPalindrome(String s) {
        String result=s.replaceAll("[^a-zA-Z0-9]","").toLowerCase();
        StringBuilder sb=new StringBuilder();
        for(int i=result.length()-1;i>=0;i--){
            sb.append(result.charAt(i));
        }
        return result.equals(sb.toString());
    }
}
