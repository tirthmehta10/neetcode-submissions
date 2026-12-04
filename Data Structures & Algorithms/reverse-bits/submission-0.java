class Solution {
    public int reverseBits(int n) {
       StringBuilder sb = new StringBuilder(Integer.toBinaryString(n));
        
        // Pad to 32 bits by adding leading zeros if necessary
        while (sb.length() < 32) {
            sb.insert(0, "0");
        }
        
        // Reverse the binary string
        sb.reverse();
        
        // Convert the reversed binary string back to an integer
        return (int) Long.parseLong(sb.toString(), 2);
    }
}
