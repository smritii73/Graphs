import java.util.*;
public class UndirectedAdjencyMatrix {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[][] adjencyMatrix = new int[n+1][n+1];
        for(int i=0;i<m;i++){
            int u = sc.nextInt();
            int v = sc.nextInt();
            adjencyMatrix[u][v] = 1;
            adjencyMatrix[v][u] = 1;
        }
    }     
}