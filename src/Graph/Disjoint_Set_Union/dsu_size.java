package Graph.Disjoint_Set_Union;
import java.util.*;
public class dsu_size {
    static class disjoin_set {
        int n;
        int parent[];
        int size[];
        disjoin_set(int n){
            this.n = n;
            parent = new int[n];
            size = new int[n];
            for(int i = 0; i < n; i++){
                parent[i] = i;
                size[i] = 0;
            }
        }
        public int find_parent(int n){
            if(n != parent[n]) {
                parent[n] = find_parent(parent[n]);
            }
            return parent[n];
        }
        public void unionByRank(int a,int b){
            int parent_a = find_parent(a);
            int parent_b = find_parent(b);
            if(parent_a == parent_b){
                return ;
            }
            if(size[parent_a] < size[parent_b]){
                parent[parent_a] = parent_b;
                size[parent_b] += size[parent_a];
            }
            else{
                parent[parent_b] = parent_a;
                size[parent_a] += size[parent_b];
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