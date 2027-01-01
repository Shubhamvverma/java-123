// Valid Anagram (LeetCode 242)
// Approach: frequency count — pehli string ke har letter ki ginti badhao,
// dusri string ke har letter ki ginti ghatao.
// Agar aakhir me saari ginti zero hai, to dono anagram hain.
// Time: O(n), Space: O(1) — sirf 26 letters ka array

public class ValidAnagram {

    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false; // lambai alag hai to anagram ho hi nahi sakta
        }

        int[] count = new int[26]; // a-z har letter ki ginti

        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++; // s ka letter mila, ginti badhao
            count[t.charAt(i) - 'a']--; // t ka letter mila, ginti ghatao
        }

        for (int c : count) {
            if (c != 0) {
                return false; // koi letter zyada ya kam hai
            }
        }
        return true;
    }

    public static void main(String[] args) {
        ValidAnagram solution = new ValidAnagram();

        System.out.println(solution.isAnagram("anagram", "nagaram")); // Output: true
        System.out.println(solution.isAnagram("rat", "car"));         // Output: false
    }
}
