import java.util.*;
public class BFS {
    public static void main(String[] args){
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
        bfs(1,adjencyList,n);
    }    
    public static void bfs(int start, ArrayList<ArrayList<Integer>> adjencyList, int n){
        Queue<Integer> queue = new LinkedList<>();
        int[] visited = new int[n+1];
        queue.add(start);
        visited[start] = 1;
        while(!queue.isEmpty()){
            int currentNode = queue.poll();
            System.out.print(currentNode + " ");
            for(int neighbor : adjencyList.get(currentNode)){
                if(visited[neighbor] == 0){
                    queue.add(neighbor);
                    visited[neighbor] = 1;
                }
            }
        }
    }
}
