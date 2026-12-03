package Graph.Disjoint_Set_Union;
import java.util.*;
public class dsu_rank {
    static class disjoin_set {
        int n;
        int parent[];
        int rank[];
        disjoin_set(int n){
            this.n = n;
            parent = new int[n];
            rank = new int[n];
            for(int i = 0; i < n; i++){
                parent[i] = i;
                rank[i] = 0;
            }
        }
        public int find_parent(int n){
            if(n != parent[n]) {
                parent[n] = find_parent(parent[n]);
            }
            return parent[n];
        }
        public void unionByRank(int u, int v) {
            int pu = find_parent(u);
            int pv = find_parent(v);
            if (pu == pv) return;

            if (rank[pu] < rank[pv]) {
                parent[pu] = pv;
            } else if (rank[pv] < rank[pu]) {
                parent[pv] = pu;
            } else {
                parent[pv] = pu;
                rank[pu]++;
            }
        }
    }
    public static void main(String[] args){
        disjoin_set ds = new disjoin_set(7);
        ds.unionByRank(1, 2);
        ds.unionByRank(2, 3);
        System.out.println(ds.find_parent(1) == ds.find_parent(3)); // true
    }
}