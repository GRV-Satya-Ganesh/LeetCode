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

        sb.append(s.charAt(i));
        helper(s, result, sb, i+1);
        sb.deleteCharAt(i);

        if(!Character.isDigit(s.charAt(i))){
            if(Character.isLowerCase(s.charAt(i))) sb.append(Character.toUpperCase(s.charAt(i)));
            else if(Character.isUpperCase(s.charAt(i))) sb.append(Character.toLowerCase(s.charAt(i)));
            
            helper(s, result, sb, i+1);
            sb.deleteCharAt(i);
        }
    }
}