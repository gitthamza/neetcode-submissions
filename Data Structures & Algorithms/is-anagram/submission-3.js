class Solution {
    /**
     * @param {string} s
     * @param {string} t
     * @return {boolean}
     */
    isAnagram(s, t) {

        let s_map = new Map();
        for (let i=0; i < s.length; i++){
            if (s_map.has(s[i])){
                s_map.set(s[i],s_map.get(s[i])+1);
            }
            else{
                s_map.set(s[i],1);
            }
        }
        let t_map = new Map();
        for (let i=0; i < t.length; i++){
            if (t_map.has(t[i])){
                t_map.set(t[i],t_map.get(t[i])+1);
            }
            else{
                t_map.set(t[i],1);
            }
        }
        if (t_map.size !== s_map.size){
            return false;
        }
        let testVal;
        for (let [key, value] of s_map){
            testVal = t_map.get(key);
            if (value !== testVal || (testVal ===undefined && !t_map.has(key))){
                return false;
            }
        }
        return true;
    }
}
