class Solution {
    /**
     * @param {string} s
     * @param {string} t
     * @return {boolean}
     */
    isAnagram(s, t) {

        let s_arr = [];
        let t_arr = [];
        for (let i=0; i < s.length; i++){
            s_arr.push(s[i]);
        }
        for (let j=0; j < t.length; j++){
            t_arr.push(t[j]);
        }

        s_arr.sort();
        t_arr.sort();

        return s_arr.join("") === t_arr.join("");
    }
}
