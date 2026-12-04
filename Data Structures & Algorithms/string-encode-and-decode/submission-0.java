class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String s : strs) {
            sb.append(s);
            sb.append(":;");
        }
        return sb.toString(); 
    }

    public List<String> decode(String str) {
        ArrayList<String> li = new ArrayList<>();
        String s1 = ""; // Fix: Correct string initialization with double quotes
        for (int i = 0; i < str.length(); i++) {
            if (i + 1 < str.length() && str.charAt(i) == ':' && str.charAt(i + 1) == ';') {
                li.add(s1);
                i++; // Skip the next character as part of ":;"
                s1 = ""; // Reset the temporary string
            } else {
                s1 += str.charAt(i); // Append current character to s1
            }
        }
        return li;
    }
}
