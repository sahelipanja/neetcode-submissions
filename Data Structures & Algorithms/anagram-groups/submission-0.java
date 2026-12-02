class Solution 
{
    public List<List<String>> groupAnagrams(String[] strs){
        HashMap<String, List<String>> anagram = new HashMap<>();

        for (String str : strs) {
           
            char[] a = str.toCharArray();
            Arrays.sort(a);
            String sortedkey = String.valueOf(a);
   
            
            anagram.computeIfAbsent(sortedkey, k -> new ArrayList<>()).add(str);
        }

        
        return new ArrayList<>(anagram.values());
    }
    }

