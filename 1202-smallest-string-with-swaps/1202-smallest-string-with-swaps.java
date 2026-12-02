
class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        int[] parent = new int[n];

        for (int i = 0; i < n; i++)
            parent[i] = i;

        for (List<Integer> p : pairs) {
            int a = find(parent, p.get(0));
            int b = find(parent, p.get(1));

            parent[a] = b;
        }

        Map<Integer, List<Integer>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find(parent, i);
            map.putIfAbsent(root, new ArrayList<>());
            map.get(root).add(i);
        }

        char[] ans = s.toCharArray();

        for (List<Integer> list : map.values()) {
            List<Character> chars = new ArrayList<>();

            for (int i : list)
                chars.add(ans[i]);

            Collections.sort(chars);
            Collections.sort(list);

            for (int i = 0; i < list.size(); i++)
                ans[list.get(i)] = chars.get(i);
        }

        return new String(ans);
    }

    int find(int[] parent, int x) {
        if (parent[x] != x)
            parent[x] = find(parent, parent[x]);

        return parent[x];
    }
}