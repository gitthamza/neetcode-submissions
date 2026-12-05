class Solution {
    public boolean isAnagram(String s, String t) {
        char[] s_arr = s.toCharArray();
        char[] t_arr = t.toCharArray();
        Arrays.sort(s_arr); Arrays.sort(t_arr);
        
        String ss = new String(s_arr);
        String tt = new String(t_arr);

        return ss.equalsIgnoreCase(tt);
    }
}
