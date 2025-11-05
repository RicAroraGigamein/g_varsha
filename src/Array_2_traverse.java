
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.*;

public class Array_2_traverse {

    public static void main(String[] args) {
        int[] a = {10, 20, 30, 40, 50};
        int[][] m = {
            {1,  2,  3},
            {4,  5,  6},
            {7,  8,  9}
        };

        // 1) Classic for (forward)
        for (int i = 0; i < a.length; i++) {
            int x = a[i];
            // use x
        }

        // 2) Classic for (reverse)
        for (int i = a.length - 1; i >= 0; i--) {
            int x = a[i];
        }

        // 3) Classic for with step k
        int k = 2; // every 2nd element
        for (int i = 0; i < a.length; i += k) {
            int x = a[i];
        }

        // 4) Enhanced for-each (no index)
        for (int x : a) {
            // use x
        }

        // 5) While loop
        int i = 0;
        while (i < a.length) {
            int x = a[i];
            i++;
        }

        // 6) Do-while loop
        i = 0;
        if (a.length > 0) {
            do {
                int x = a[i];
                i++;
            } while (i < a.length);
        }

        // 7) Streams – IntStream over indices
        IntStream.range(0, a.length).forEach(idx -> {
            int x = a[idx];
        });

        // 8) Streams – Arrays.stream (no index)
        Arrays.stream(a).forEach(x -> {
            // use x
        });

        // 9) Streams – with index via AtomicInteger (hacky, but sometimes handy)
        AtomicInteger idx = new AtomicInteger(0);
        Arrays.stream(a).forEach(x -> {
            int i2 = idx.getAndIncrement();
            // use x and i2
        });

        // 10) Parallel stream (be careful with order/side effects)
        Arrays.stream(a).parallel().forEach(x -> {
            // parallel work
        });

        // 11) Recursion (not typical for large arrays)
        recurseForward(a, 0);
        recurseReverse(a, a.length - 1);

        // 12) Two-pointers (common in DSA)
        int l = 0, r = a.length - 1;
        while (l < r) {
            int left = a[l], right = a[r];
            // process pair (left, right)
            l++; r--;
        }

        // 13) Sliding window of size w
        int w = 3;
        if (a.length >= w) {
            int windowSum = 0;
            for (i = 0; i < w; i++) windowSum += a[i];
            // process first window [0..w-1]
            for (i = w; i < a.length; i++) {
                windowSum += a[i] - a[i - w];
                // process window [i-w+1..i]
            }
        }

        // 14) Circular traversal starting at s (mod indexing)
        int s = 2;
        for (int t = 0; t < a.length; t++) {
            int x = a[(s + t) % a.length];
            // use x in circular order
        }

        // ===== 2D ARRAY TRAVERSAL PATTERNS =====

        // 15) Row-major (standard)
        for (int r = 0; r < m.length; r++) {
            for (int c = 0; c < m[r].length; c++) {
                int x = m[r][c];
            }
        }

        // 16) Column-major
        for (int c = 0; c < m[0].length; c++) {
            for (int r2 = 0; r2 < m.length; r2++) {
                int x = m[r2][c];
            }
        }

        // 17) Reverse row-major
        for (int r2 = m.length - 1; r2 >= 0; r2--) {
            for (int c2 = m[r2].length - 1; c2 >= 0; c2--) {
                int x = m[r2][c2];
            }
        }

        // 18) Zigzag (left->right on even rows, right->left on odd rows)
        for (int r2 = 0; r2 < m.length; r2++) {
            if (r2 % 2 == 0) {
                for (int c2 = 0; c2 < m[r2].length; c2++) {
                    int x = m[r2][c2];
                }
            } else {
                for (int c2 = m[r2].length - 1; c2 >= 0; c2--) {
                    int x = m[r2][c2];
                }
            }
        }

        // 19) Diagonals (top-left to bottom-right)
        int R = m.length, C = m[0].length;
        for (int start = 0; start < R + C - 1; start++) {
            int r2 = Math.max(0, start - (C - 1));
            int c2 = Math.min(C - 1, start);
            while (r2 < R && c2 >= 0) {
                int x = m[r2][c2];
                r2++; c2--;
            }
        }

        // 20) Spiral order (layer by layer)
        spiral(m);
    }

    // --- Helpers ---

    static void recurseForward(int[] a, int i) {
        if (i == a.length) return;
        int x = a[i];
        recurseForward(a, i + 1);
    }

    static void recurseReverse(int[] a, int i) {
        if (i < 0) return;
        int x = a[i];
        recurseReverse(a, i - 1);
    }

    static void spiral(int[][] m) {
        if (m.length == 0) return;
        int top = 0, left = 0, bottom = m.length - 1, right = m[0].length - 1;
        while (top <= bottom && left <= right) {
            for (int c = left; c <= right; c++) { int x = m[top][c]; }
            top++;
            for (int r = top; r <= bottom; r++) { int x = m[r][right]; }
            right--;
            if (top <= bottom) {
                for (int c = right; c >= left; c--) { int x = m[bottom][c]; }
                bottom--;
            }
            if (left <= right) {
                for (int r = bottom; r >= top; r--) { int x = m[r][left]; }
                left++;
            }
        }
    }
}
