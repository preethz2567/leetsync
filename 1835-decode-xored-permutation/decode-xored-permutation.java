class Solution {
    public int[] decode(int[] encoded) {
        int n = encoded.length;
        int[] perm = new int[n+1];

        int nxor = 0;
        for (int i = 1; i <= n+1; i++) nxor ^= i;

        int axor = 0;
        for (int i=0 ;i<n ;i+=2) axor ^= encoded[i];

        int last = nxor ^ axor;

        perm[n] = last;

        for (int i = n - 1; i >= 0; i--) {
            perm[i] = encoded[i] ^ perm[i + 1];
        }

        return perm;
    }
}