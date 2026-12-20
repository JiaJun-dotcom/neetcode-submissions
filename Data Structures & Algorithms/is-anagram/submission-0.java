class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        // Make use of 2 separate hashmaps to store key-value pairs, whereby key is each letter in each string and value is number of times that letter appeared in the string.
        // With 2 separate iterations each looping throughout each string to fill the 2 hashmaps, we can then compare all keys in each hashmap(O(1) time).
        HashMap<Character, Integer> stringS = new HashMap<>();
        HashMap<Character, Integer> stringT = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (!stringS.containsKey(c)) {
                stringS.put(c, 1);
            } else {
                int countS = stringS.get(c);
                countS += 1;
                stringS.put(c, countS);
            }
        }

        for (int j = 0; j < t.length(); j++) {
            char f = t.charAt(j);
            if (!stringT.containsKey(f)) {
                stringT.put(f, 1);
            } else {
                int countT = stringT.get(f);
                countT += 1;
                stringT.put(f, countT);
            }
        }

        for (Character key: stringS.keySet()) {
            if (!Objects.equals(stringS.get(key), stringT.get(key))) {
                return false;
            } 
        }
        return true;
    }
}
