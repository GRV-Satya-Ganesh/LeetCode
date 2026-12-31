class Solution {
    public List<String> letterCasePermutation(String s) {
        List<String> result = new ArrayList<>();
        StringBuilder sb = new StringBuilder();

        helper(s, result, sb, 0);

        return result;
    }

    private void helper(String s, List<String> result, StringBuilder sb, int i){
        if(sb.length() == s.length()){
            result.add(new String(sb));
            return;
        }
        else if(i == s.length()) return;

        char c = s.charAt(i);

        sb.append(c);
        helper(s, result, sb, i+1);
        sb.deleteCharAt(i);

        if(!(c >= '0' && c <= '9')){
            if(Character.isLowerCase(c)) sb.append(Character.toUpperCase(c));
            else if(Character.isUpperCase(c)) sb.append(Character.toLowerCase(c));

            helper(s, result, sb, i+1);
            sb.deleteCharAt(i);
        }
    }
}