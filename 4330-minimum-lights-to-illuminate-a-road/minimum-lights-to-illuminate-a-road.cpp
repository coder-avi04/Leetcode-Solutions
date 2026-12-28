class Solution {
public:
    int minLights(vector<int>& lights) {
        int n = lights.size();
vector<int> diff(n + 1, 0);

for (int i = 0; i < n; i++) {
    int v = lights[i];
    if (v == 0) continue;

    int cover = max(0, i - v);
    int gap = min(n - 1, i + v);

    diff[cover] += 1;
    diff[gap + 1] -= 1;
}

int cover = 0, gap = 0, total = 0;

for (int i = 0; i < n; i++) {
    cover += diff[i];

    if (cover > 0) {
        if (gap > 0) {
            total += (gap + 2) / 3;
            gap = 0;
        }
    } else {
        gap++;
    }
}

if (gap > 0) {
    total += (gap + 2) / 3;
}

return total;
    }
};