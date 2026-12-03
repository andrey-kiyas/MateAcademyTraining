package MateAcademy.leetcode.LC02Medium;

import java.util.*;

public class LC1202SmallestStringWithSwaps {
    public static void main(String[] args) {
        LC1202SmallestStringWithSwaps solver = new LC1202SmallestStringWithSwaps();

        System.out.println(solver.smallestStringWithSwaps("dcab",
                List.of(List.of(0, 3), List.of(1, 2)))); // bacd

        System.out.println(solver.smallestStringWithSwaps("dcab",
                List.of(List.of(0, 3), List.of(1, 2), List.of(0, 2)))); // abcd

        System.out.println(solver.smallestStringWithSwaps("cba",
                List.of(List.of(0, 1), List.of(1, 2)))); // abc
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        UnionFind uf = new UnionFind(n);

        for (List<Integer> pair : pairs) {
            uf.union(pair.get(0), pair.get(1));
        }

        Map<Integer, List<Integer>> groups = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = uf.find(i);
            groups.computeIfAbsent(root, k -> new ArrayList<>()).add(i);
        }

        char[] result = new char[n];

        for (List<Integer> indices : groups.values()) {
            List<Character> chars = new ArrayList<>(indices.size());
            for (int idx : indices) {
                chars.add(s.charAt(idx));
            }
            Collections.sort(chars);

            for (int i = 0; i < indices.size(); i++) {
                result[indices.get(i)] = chars.get(i);
            }
        }

        return new String(result);
    }

    private static class UnionFind {
        private final int[] parent;
        private final int[] rank;

        UnionFind(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        int find(int node) {
            if (parent[node] != node) {
                parent[node] = find(parent[node]);
            }
            return parent[node];
        }

        void union(int x, int y) {
            int rootX = find(x);
            int rootY = find(y);
            if (rootX != rootY) {
                if (rank[rootX] < rank[rootY]) {
                    parent[rootX] = rootY;
                } else if (rank[rootX] > rank[rootY]) {
                    parent[rootY] = rootX;
                } else {
                    parent[rootY] = rootX;
                    rank[rootX]++;
                }
            }
        }
    }
}
