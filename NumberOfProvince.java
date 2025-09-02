import java.util.*;
public class NumberOfProvince {
    public static void dfs(int currentNode, ArrayList<ArrayList<Integer>> adjacencyList, int[] visited) {
        visited[currentNode] = 1;
        for (int neighbour : adjacencyList.get(currentNode)) {
            if (visited[neighbour] == 0) {
                dfs(neighbour, adjacencyList, visited);
            }
        }
    }

    static int numProvinces(ArrayList<ArrayList<Integer>> adj, int V) {
        int connectedComponentsCount = 0;
        int[] visited = new int[V];  // 0-based
        for (int i = 0; i < V; i++) {
            if (visited[i] == 0) {
                dfs(i, adj, visited);
                connectedComponentsCount++;
            }
        } return connectedComponentsCount;
    }
}