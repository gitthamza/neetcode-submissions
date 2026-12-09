class Solution {
    /**
     * @param {string[]} strs
     * @return {string[][]}
     */
    groupAnagrams(strs) {
        let map = new Map();
        for (const s of strs){
            let str = s.split('').sort().join('');
            if (!map.has(str)){
                map.set(str, []);
            }
            map.get(str).push(s);
        }
        //return [...map.values()];
        return Array.from(map.values());
    }
}
