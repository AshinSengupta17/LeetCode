class Solution {
    public List<List<Integer>> generate(int numRows) {
       List<List<Integer>> triangle = new ArrayList<>();

        for (int i = 0; i < numRows; i++) {
            List<Integer> row = new ArrayList<>();
            long num = 1;
            for (int j = 0; j <= i; j++) {
                row.add((int) num);
                num = num * (i - j) / (j + 1);   // binomial coefficient formula
            }
            triangle.add(row);
        }
        return triangle;
    }
}