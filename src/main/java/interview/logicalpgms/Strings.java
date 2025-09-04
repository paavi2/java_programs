package interview.logicalpgms;

import java.util.*;

public class Strings {

    public static void main(String[] args) {
//        System.out.println("output ==========> "+lengthOfLongestSubstringWithCollection("pavithraprakash"));
//        printAllNonRepeatingSubStr("pavithraprakash");
//        List<String> str = buildSubstringLengthMap("pavithraprakash");
//        Collections.sort(str);
//        System.out.println("Max Length :: "+str.get(str.size()-1).length());
//        System.out.println("Min Length :: "+str.get(0).length());
//
//        //Convert Array to Object & get min value of array
//        List<Integer> list = Arrays.asList(1,10,9,100,2);
//        Collections.sort(list);
//        System.out.println("Max Value :: "+list.get(list.size() - 1));
//        System.out.println("Min Value :: "+list.get(0));
//
//        permute("abc","");

        System.out.println(longestCommonPrefix(new String[]{"flowers","flo","fl"}));
    }

    //Sliding Window
    public static int lengthOfLongestSubstringWithoutCollection(String str){
        int[] last = new int[256];
        Arrays.fill(last, -1);
        int start = 0, max = 0;

        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (last[c] >= start) start = last[c] + 1;
            last[c] = i;
            max = Math.max(max, i - start + 1);
        }
        return max;
    }

    // Returns the length of the longest substring without repeating characters.
    // Sliding window + HashSet to keep the current window unique.
    public static int lengthOfLongestSubstringWithCollection(String s) {
        Set<Character> set = new HashSet<>(); // holds unique characters in current window
        int left = 0; // left side of the window (inclusive)
        int max = 0; // best (max) window length seen so far

        // Expand the window by moving 'right'
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            // If 'c' is already in the window, shrink from the left
            // until 'c' can be added (i.e., the duplicate is removed).
            while (set.contains(c)) {
                set.remove(s.charAt(left));  // remove the leftmost char
                left++; // move left boundary rightwards
            }
            // Now it's safe to include the new character
            set.add(c);

            // Update the maximum length with the current window size
            max = Math.max(max, right - left + 1);
        }
        return max;
    }

    public static void printAllNonRepeatingSubStr(String s){
        // 1) Print ALL non-repeating substrings (by start position)
        System.out.println("All non-repeating substrings:");
        int maxLen = 0; // we will also track the longest length while printing
        for (int i = 0; i < s.length(); i++) {
            boolean[] seen = new boolean[256]; // mark chars we've seen in this start
            for (int j = i; j < s.length(); j++) {
                char c = s.charAt(j);
                if (seen[c])
                    break;              // stop when we hit a repeat
                seen[c] = true;                  // mark this char as seen
                String sub = s.substring(i, j + 1);
                System.out.println(sub);
                if (sub.length() > maxLen) maxLen = sub.length();
            }
        }
    }

    // Build a map: substring -> its length (only non-repeating substrings)
    public static List<String> buildSubstringLengthMap(String s) {
//        Map<String, Integer> map = new LinkedHashMap<>(); // preserves insertion order
        List<String> substrSet = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            Set<Character> seen = new HashSet<>();
            for (int j = i; j < s.length(); j++) {
                char c = s.charAt(j);
                boolean isAdded = seen.add(c);
                if (!isAdded)
                    break;              // stop when a repeat appears
                String sub = s.substring(i, j + 1);
                substrSet.add(sub);   // store substring -> length
            }
        }
        System.out.println(substrSet);
        return substrSet;
    }

    static void permute(String str, String prefix) {
        if (str.length() == 0) {
            System.out.println(prefix);
        } else {
            for (int i = 0; i < str.length(); i++) {
                String rem = str.substring(0,i) + str.substring(i+1);
                String tmp = prefix + str.charAt(i);
                permute(rem,tmp);
            }
        }
    }

    public static String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) return "";

        String prefix = strs[0]; // take first word as prefix

        for (int i = 1; i < strs.length; i++) {
            // shrink prefix until it matches with strs[i]
            while (strs[i].indexOf(prefix) != 0) {
                prefix = prefix.substring(0, prefix.length() - 1);
                if (prefix.isEmpty()) return "";
            }
        }
        return prefix;
    }

}
