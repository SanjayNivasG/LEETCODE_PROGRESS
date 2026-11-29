
class Solution {
    int[] parent;

    int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int a = find(requests[i][0]);
            int b = find(requests[i][1]);

            boolean valid = true;

            if (a != b) {
                for (int[] r : restrictions) {
                    int x = find(r[0]);
                    int y = find(r[1]);

                    if ((x == a && y == b) || (x == b && y == a)) {
                        valid = false;
                        break;
                    }
                }
            }

            if (valid) {
                parent[a] = b;
                ans[i] = true;
            } else {
                ans[i] = false;
            }
        }

        return ans;
    }
}
