package Graph.Disjoint_Set_Union;


import java.util.*;

class DSU_BY_HASHMAP {

    HashMap<Integer, Integer> parent = new HashMap<>();
    HashMap<Integer, Integer> size = new HashMap<>();

    DSU_BY_HASHMAP(int[] nums) {
        for (int num : nums) {
            parent.putIfAbsent(num, num);
            size.putIfAbsent(num, 1);
        }
    }

    public int find(int x) {
        if (!parent.containsKey(x)) {
            parent.put(x, x);
            size.put(x, 1);
        }

        if (x != parent.get(x)) {
            parent.put(x, find(parent.get(x)));
        }

        return parent.get(x);
    }

    public boolean union(int x, int y) {
        int rx = find(x);
        int ry = find(y);

        if (rx == ry) return false;

        if (size.get(rx) < size.get(ry)) {
            parent.put(rx, ry);
            size.put(ry, size.get(rx) + size.get(ry));
        } else {
            parent.put(ry, rx);
            size.put(rx, size.get(rx) + size.get(ry));
        }

        return true;
    }
}

class Solution {

    public int minOperations() {
        int nums[] = {1,2,3,3,1,4};
        int n = nums.length;
        int ans = 0;

        DSU_BY_HASHMAP dsu = new DSU_BY_HASHMAP(nums);

        for (int i = 0; i < n / 2; i++) {
            if (nums[i] != nums[n-i-1] &&
                    dsu.union(nums[i], nums[n-i-1])) {
                ans++;
            }
        }

        return ans;
    }
}

