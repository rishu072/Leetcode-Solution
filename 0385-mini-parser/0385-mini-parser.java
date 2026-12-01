class Solution {
    
        public NestedInteger helper(String s, int[] index) {
        //Single integer
        if (s.charAt(index[0]) != '[') {

            int start = index[0];

            while (index[0] < s.length()
                    && s.charAt(index[0]) != ','
                    && s.charAt(index[0]) != ']') {
                index[0]++;
            }

            int num = Integer.parseInt(s.substring(start, index[0]));

            return new NestedInteger(num);
        }
        //Nested list
        NestedInteger list = new NestedInteger();

        index[0]++; // Skip '['

        while (index[0] < s.length()
                && s.charAt(index[0]) != ']') {

            if (s.charAt(index[0]) == ',') {
                index[0]++;
            } else {
                list.add(helper(s, index));
            }
        }
        index[0]++; // Skip ']'
        return list;
    }

    public NestedInteger deserialize(String s) {
        int[] index = {0};
        return helper(s, index);
    }
}
