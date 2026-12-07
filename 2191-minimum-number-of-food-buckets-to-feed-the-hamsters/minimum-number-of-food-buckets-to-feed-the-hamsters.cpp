class Solution {
public:
    int minimumBuckets(string street) {
        int buckets = 0;

        for (int i = 0; i < street.length(); i++) {
            if (street[i] != 'H')
                continue;

            
            if (i > 0 && street[i - 1] == 'B')
                continue;

            
            if (i + 1 < street.length() && street[i + 1] == '.') {
                street[i + 1] = 'B';
                buckets++;
            }
            
            else if (i > 0 && street[i - 1] == '.') {
                street[i - 1] = 'B';
                buckets++;
            }
           
            else {
                return -1;
            }
        }

        return buckets;
    }
};