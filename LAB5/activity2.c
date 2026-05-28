#include <stdio.h>
#include <stdlib.h>

void matMul(float *a, float *b, float *c, int N) {
    for (int i = 0; i < N; i++) {
        for (int j = 0; j < N; j++) {
            c[i * N + j] = 0;
            for (int k = 0; k < N; k++) {
                c[i * N + j] += a[i * N + k] * b[k * N + j];
            }
        }
    }
}

void matInv(float *a, float *inv) {
    float det = a[0] * a[3] - a[1] * a[2];
    if (det != 0) {
        inv[0] = a[3] / det;
        inv[1] = -a[1] / det;
        inv[2] = -a[2] / det;
        inv[3] = a[0] / det;
    }
}

int main() {
    int N = 2;
    float a[4] = {4, 7, 2, 6};
    float b[4] = {1, 0, 0, 1};
    float c[4], inv[4];

    matMul(a, b, c, N);
    printf("a) Matrix Multiplication:\n%.1f %.1f\n%.1f %.1f\n\n", c[0], c[1], c[2], c[3]);

    matInv(a, inv);
    printf("b) Matrix Inverse:\n%.2f %.2f\n%.2f %.2f\n", inv[0], inv[1], inv[2], inv[3]);

    return 0;
}