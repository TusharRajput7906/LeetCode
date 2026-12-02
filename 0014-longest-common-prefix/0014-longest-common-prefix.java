class Solution {
    public String longestCommonPrefix(String[] strs) {
        Arrays.sort(strs);
        String str1=strs[0];
        String str2=strs[strs.length-1];
        StringBuilder str=new StringBuilder();
        int i=0;
        while(i<str1.length() && i<str2.length() && str1.charAt(i)==str2.charAt(i)){
            str.append(str1.charAt(i));
            i++;
        }
        return str.toString();
    }
}