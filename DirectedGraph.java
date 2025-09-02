import java.util.*;
public class DirectedGraph {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        ArrayList<ArrayList<Integer>> adjencyList = new ArrayList<>(n+1); //empty list
        for(int i=0;i<=n;i++) adjencyList.add(new ArrayList<>()); //array of array
        for(int i=0;i<m;i++){
            int u = sc.nextInt();
            int v = sc.nextInt();
            adjencyList.get(u).add(v);
        }
    }  
}