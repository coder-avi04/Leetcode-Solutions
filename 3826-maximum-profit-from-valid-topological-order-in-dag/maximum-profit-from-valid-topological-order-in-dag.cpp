class Solution {
public:
    int maxProfit(int n, vector<vector<int>>& edges, vector<int>& score) {
        
        int totalStates = 1 << n;
vector<int> prerequisite(n, 0);
vector<int> best(totalStates, -1);

for (auto &e : edges) {
    prerequisite[e[1]] |= (1 << e[0]);
}

best[0] = 0;

for (int state = 0; state < totalStates; state++) {
    if (best[state] < 0) continue;

    int rank = __builtin_popcount((unsigned)state) + 1;

    int remaining = (totalStates - 1) ^ state;

    while (remaining) {
        int bit = remaining & -remaining;
        int node = __builtin_ctz((unsigned)bit);

        remaining -= bit;

        if ((state & prerequisite[node]) != prerequisite[node])
            continue;

        int nextState = state | bit;
        int value = best[state] + rank * score[node];

        if (value > best[nextState]) {
            best[nextState] = value;
        }
    }
}

return best[totalStates - 1];
    }
};