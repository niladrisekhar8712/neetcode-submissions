class Solution {

    public String encode(List<String> strs) {
        String encoded = "";

        for(String str : strs){
            encoded += Integer.toString(str.length()) + '#' + str;
        }
        System.out.println(encoded);
        return encoded;
    }

    public List<String> decode(String s) {
        int j = 0;
        int n = s.length();
        List<String> list = new ArrayList<>();
        while(j<n){
            int readLen = 0;
            while(s.charAt(j) != '#'){
                readLen = readLen*10 + s.charAt(j) - '0';
                j++;
            }
            // now jth char is a # skip in
            j++;
            //now read readLen no of chars
            String word = "";
            while(readLen > 0){
                word += s.charAt(j);
                j++;
                readLen--;
            }
            // now the jth char is a digit, keep for next iter save the word
            list.add(word);
        }
        return list;
    }
}
