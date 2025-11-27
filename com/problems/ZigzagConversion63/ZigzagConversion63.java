package problems.ZigzagConversion63;

class Solution {
    public String convert(String s, int numRows) {
        char[][] mat = new char[numRows][s.length()];
        int row = 0;
        int col = 0;
        for(int i=0;i<s.length();){
            while(row<numRows && i<s.length()){
                char ch = s.charAt(i);
                mat[row][col] = ch;
                row++;
                i++;
            }
            row=0;
            col++;
            int dianul = numRows - 2;
            while(numRows>1 && col!=0 && col%(numRows-1)!=0 && i<s.length()){
                char ch = s.charAt(i);
                mat[dianul][col] = ch;
                dianul--;
                i++;
                col++;
            }
            row = 0;
        }
        int matR = mat.length;
        int matC = mat[0].length;
        String result = "";
        for(int i=0;i<matR;i++){
            for(int j=0;j<matC;j++){
                if (mat[i][j] != '\0') {
                    result += mat[i][j];
                }
            }
        }
        return result;
    }
}
public class ZigzagConversion63{
    public static void main(String[] args) {
        Solution sol = new Solution();

        String s = "PAYPALISHIRING";
        int numRows = 5;
        String result = sol.convert(s, numRows);
        System.out.println("Input: " + s);
        System.out.println("Number of Rows: " + numRows);
        System.out.println("Converted String: " + result);
    }
}