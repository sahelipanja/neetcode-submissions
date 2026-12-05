class Solution {

    public String encode(List<String> strs) {
        StringBuilder encoded=new StringBuilder();

        for(String a:strs){
            encoded.append(a.length())
            .append('#')
            .append(a);
        }
        return encoded.toString();
    }

    public List<String> decode(String str) {
        List<String> result = new ArrayList<>();
        int i = 0;

        while (i < str.length()) {
            int delimiter = str.indexOf('#', i);

            int length = Integer.parseInt(
                str.substring(i, delimiter)
            );

            int start = delimiter + 1;
            int end = start + length;

            result.add(str.substring(start, end));
            i = end;
        }

        return result;
    }
}
