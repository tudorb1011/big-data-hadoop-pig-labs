#include <mpi.h>
#include <stdio.h>

#define N 2

int main(int argc, char** argv) {
    MPI_Init(&argc, &argv);
    int rank, size;
    MPI_Comm_rank(MPI_COMM_WORLD, &rank);
    MPI_Comm_size(MPI_COMM_WORLD, &size);

    if (size < 3) {
        if (rank == 0) printf("Error: Run with at least 3 processes (mpirun -np 3 ./homework)\n");
        MPI_Finalize();
        return 0;
    }

    int array[6] = {10, 20, 30, 40, 50, 60};
    int local_sum = 0;
    double start, end;

    start = MPI_Wtime();

    if (rank == 0) {
        for(int i=0; i<3; i++) local_sum += array[i];
        MPI_Send(&local_sum, 1, MPI_INT, 2, 0, MPI_COMM_WORLD);
    } else if (rank == 1) {
        for(int i=3; i<6; i++) local_sum += array[i];
        MPI_Send(&local_sum, 1, MPI_INT, 2, 0, MPI_COMM_WORLD);
    } else if (rank == 2) {
        int s1, s2;
        MPI_Recv(&s1, 1, MPI_INT, 0, 0, MPI_COMM_WORLD, MPI_STATUS_IGNORE);
        MPI_Recv(&s2, 1, MPI_INT, 1, 0, MPI_COMM_WORLD, MPI_STATUS_IGNORE);
        end = MPI_Wtime();
        printf("HW 1 - Final Sum: %d\n", s1 + s2);
        printf("HW 1 - Processing Time: %f seconds\n\n", end - start);
    }

    int A[N][N] = {{1, 2}, {3, 4}};
    int B[N][N] = {{2, 0}, {1, 2}};
    int C[N][N] = {{0, 0}, {0, 0}};

    if (rank == 0) {
        for(int j=0; j<N; j++) {
            for(int k=0; k<N; k++) C[0][j] += A[0][k] * B[k][j];
        }
        MPI_Recv(C[1], N, MPI_INT, 1, 1, MPI_COMM_WORLD, MPI_STATUS_IGNORE);
        printf("HW 2 - Matrix Multiplication:\n%d %d\n%d %d\n", C[0][0], C[0][1], C[1][0], C[1][1]);
    } else if (rank == 1) {
        for(int j=0; j<N; j++) {
            for(int k=0; k<N; k++) C[1][j] += A[1][k] * B[k][j];
        }
        MPI_Send(C[1], N, MPI_INT, 0, 1, MPI_COMM_WORLD);
    }

    MPI_Finalize();
    return 0;
}