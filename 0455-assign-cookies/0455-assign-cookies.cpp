class Solution {
public:
    int findContentChildren(vector<int>& g, vector<int>& s) {
        sort(g.begin(), g.end());
        sort(s.begin(), s.end());

        int i = 0; // pointer for children (g)
        int j = 0; // pointer for cookies (s)

        while (i < static_cast<int>(g.size()) && j < static_cast<int>(s.size())) {
            if (s[j] >= g[i]) {
                ++i; // child i is content
            }
            ++j; // cookie j is either used or too small for all remaining children
        }

        return i;
    }
};