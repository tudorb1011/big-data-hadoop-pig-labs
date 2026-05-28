#include <mpi.h>
#include <stdio.h>

#define N 2

int main(int argc, char** argv) {
    MPI_Init(&argc, &argv);
    int rank;
    MPI_Comm_rank(MPI_COMM_WORLD, &rank);

    int arr6[6] = {1, 2, 3, 4, 5, 6};
    if (rank == 0) {
        int sum1 = 0, sum2 = 0;
        for(int i=0; i<3; i++) sum1 += arr6[i];
        MPI_Recv(&sum2, 1, MPI_INT, 1, 0, MPI_COMM_WORLD, MPI_STATUS_IGNORE);
        printf("Ex 1 - Array Sum: %d\n", sum1 + sum2);
    } else if (rank == 1) {
        int sum2 = 0;
        for(int i=3; i<6; i++) sum2 += arr6[i];
        MPI_Send(&sum2, 1, MPI_INT, 0, 0, MPI_COMM_WORLD);
    }

    int arr10[10] = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100};
    if (rank == 0) {
        float sum = 0;
        for(int i=0; i<10; i++) sum += arr10[i];
        float avg = sum / 10.0;
        MPI_Send(&avg, 1, MPI_FLOAT, 1, 1, MPI_COMM_WORLD);
    } else if (rank == 1) {
        float avg;
        MPI_Recv(&avg, 1, MPI_FLOAT, 0, 1, MPI_COMM_WORLD, MPI_STATUS_IGNORE);
        printf("Ex 2 - Array Average: %.2f\n", avg);
    }

    int A[N][N] = {{1, 2}, {3, 4}};
    int B[N][N] = {{5, 6}, {7, 8}};
    int C[N][N];

    if (rank == 0) {
        for(int j=0; j<N; j++) C[0][j] = A[0][j] + B[0][j];
        MPI_Recv(C[1], N, MPI_INT, 1, 2, MPI_COMM_WORLD, MPI_STATUS_IGNORE);
        printf("Ex 3 - Matrix Addition:\n%d %d\n%d %d\n", C[0][0], C[0][1], C[1][0], C[1][1]);
    } else if (rank == 1) {
        for(int j=0; j<N; j++) C[1][j] = A[1][j] + B[1][j];
        MPI_Send(C[1], N, MPI_INT, 0, 2, MPI_COMM_WORLD);
    }

    MPI_Finalize();
    return 0;
}