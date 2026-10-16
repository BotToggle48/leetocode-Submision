class Solution {
    public int compress(char[] chars) {
        int write = 0;
        int i = 0;
        while (i < chars.length) {
            char current = chars[i];
            int j =i;
            while (j < chars.length && chars[j] == current) {
                j++;
            }
            int count = j-i;
            chars[write] = current;
            write++;
            if (count > 1 ) {
                String countStr = String.valueOf(count);
                for (int k = 0; k < countStr.length(); k++) {
                    chars[write] = countStr.charAt(k);
                    write++;
                }
            }
            i = j;
            }
            return  write;
        

        





        
    }
}