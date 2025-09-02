
import java.util.ArrayList;
import java.util.Scanner;

public class DFS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        ArrayList<ArrayList<Integer>> adjencyList = new ArrayList<>(n+1);
        for(int i = 0;i<n;i++) adjencyList.add(new ArrayList<>());
        for(int i = 0;i<m;i++){
            int u = sc.nextInt();
            int v = sc.nextInt();
            adjencyList.get(u).add(v);
            adjencyList.get(v).add(u);
        }
        int[] visited = new int[n+1];
        dfs(1,adjencyList,visited);
    }

    public static void dfs(int node, ArrayList<ArrayList<Integer>> adjencyList, int[] visited){
        visited[node] = 1;
        System.out.print(node + " ");
        for(int neighbor : adjencyList.get(node)){
            if(visited[neighbor] == 0)  dfs(neighbor,adjencyList,visited);
        }
    }
}