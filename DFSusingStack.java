import java.util.*;
public class DFSusingStack {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); // number of nodes
        int m = sc.nextInt(); // number of edges
        ArrayList<ArrayList<Integer>> adjencyList = new ArrayList<>(n + 1);
        for (int i = 0; i <= n; i++) adjencyList.add(new ArrayList<>());
        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            adjencyList.get(u).add(v);
            adjencyList.get(v).add(u);
        }
        int[] visited = new int[n + 1];
        dfs(1, adjencyList, visited);
    }

    public static void dfs(int node, ArrayList<ArrayList<Integer>> adjencyList, int[] visited) {
        Stack<Integer> st = new Stack<>();
        st.push(node);
        visited[node] = 1;
        while (!st.isEmpty()) {
            int currentNode = st.pop();
            System.out.print(currentNode + " ");
            for (int neighbor : adjencyList.get(currentNode)) {
                if (visited[neighbor] == 0) {
                    st.push(neighbor);
                    visited[neighbor] = 1;
                }
            }
        }
    }
}