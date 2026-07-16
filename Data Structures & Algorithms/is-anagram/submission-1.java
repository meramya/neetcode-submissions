class Solution {
    public boolean isAnagram(String s, String t) {
if(s.length() != t.length()) {
				return false;
			}

			if(s.length() == 0 && t.length() == 0) {
				return true;
			}

			int[] charCount = new int[256];

		for (int i = 0; i < s.length(); i++) {
			charCount[s.charAt(i)]++;
			charCount[t.charAt(i)]--;
		}

			for (int count : charCount) {
				if(count != 0) {
					return false;
				}
			}
			return true;
			
    }
}
