import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // 1. Give each ungrouped item (-1) its own unique group ID
        int nextGroupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = nextGroupId++;
            }
        }
        int totalGroups = nextGroupId;

        // 2. Build item graph and group graph
        List<List<Integer>> itemAdj = new ArrayList<>(n);
        int[] itemInDegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemAdj.add(new ArrayList<>());
        }

        List<Set<Integer>> groupAdj = new ArrayList<>(totalGroups);
        int[] groupInDegree = new int[totalGroups];
        for (int g = 0; g < totalGroups; g++) {
            groupAdj.add(new HashSet<>());
        }

        for (int curr = 0; curr < n; curr++) {
            for (int prev : beforeItems.get(curr)) {
                // Item dependency: prev must appear before curr
                itemAdj.get(prev).add(curr);
                itemInDegree[curr]++;

                // Group dependency: if in different groups, prev's group must come before curr's group
                int prevGroup = group[prev];
                int currGroup = group[curr];
                if (prevGroup != currGroup && groupAdj.get(prevGroup).add(currGroup)) {
                    groupInDegree[currGroup]++;
                }
            }
        }

        // 3. Topologically sort groups and items
        List<Integer> sortedGroups = topoSort(totalGroups, groupAdj, groupInDegree);
        if (sortedGroups.size() < totalGroups) {
            return new int[0]; // Cycle in group dependencies
        }

        List<Integer> sortedItems = topoSort(n, itemAdj, itemInDegree);
        if (sortedItems.size() < n) {
            return new int[0]; // Cycle in item dependencies
        }

        // 4. Bucket sorted items by group, then emit in sorted group order
        Map<Integer, List<Integer>> groupToItems = new HashMap<>();
        for (int item : sortedItems) {
            groupToItems.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
        }

        int[] result = new int[n];
        int idx = 0;
        for (int g : sortedGroups) {
            List<Integer> itemsInGroup = groupToItems.get(g);
            if (itemsInGroup != null) {
                for (int item : itemsInGroup) {
                    result[idx++] = item;
                }
            }
        }

        return result;
    }

    private List<Integer> topoSort(int numNodes, List<? extends Collection<Integer>> adj, int[] inDegree) {
        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < numNodes; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>(numNodes);
        while (!queue.isEmpty()) {
            int u = queue.poll();
            order.add(u);
            for (int v : adj.get(u)) {
                if (--inDegree[v] == 0) {
                    queue.offer(v);
                }
            }
        }
        return order;
    }
}