class Solution {

    public String encode(List<String> strs) {
        // String joined = String.join("ღ", strs);
        String joined = new String();
        for (String s: strs){
            joined += s+"ღ";
        }
        

        return joined;
    }

    public List<String> decode(String str) {
        String joinedMinusBrackets = str.substring( 0, str.length() );

        // String.split()
        String[] resplit = joinedMinusBrackets.split( "ღ",-1); 
        List<String> result = new ArrayList<String>();
        for (int i=0; i<resplit.length-1; i++){
            result.add(resplit[i]);
        }
        return result;
    }
}
