#include <stdlib.h>
#include <stdio.h>
#include <mpi.h>
#include <math.h>

int prime_part ( int start, int end );

int main ( int argc, char *argv[] )
{
    int id;
    int p;
    int n = 100000; // 默认值
    int total;
    int total_part;

    MPI_Init(&argc, &argv);

    MPI_Comm_size(MPI_COMM_WORLD, &p);
    MPI_Comm_rank(MPI_COMM_WORLD, &id);

    if (argc > 1) {
        n = atoi(argv[1]);
    }

    MPI_Bcast(&n, 1, MPI_INT, 0, MPI_COMM_WORLD);

    double start_time = MPI_Wtime();

    int chunk_size = (n - 2) / p;
    int remainder = (n - 2) % p;

    int start = 2 + id * chunk_size + (id < remainder ? id : remainder);
    int end = start + chunk_size - 1 + (id < remainder ? 1 : 0);

    if (id == p - 1 && end > n) {
        end = n;
    }

    total_part = prime_part(start, end);

    MPI_Reduce(&total_part, &total, 1, MPI_INT, MPI_SUM, 0, MPI_COMM_WORLD);

    if (id == 0) {
        double end_time = MPI_Wtime();
        printf("Between 2 and %d, there are %d primes\n", n, total);
        printf("Execution time: %f seconds\n", end_time - start_time);
    }

    MPI_Finalize();
    return 0;
}

int prime_part ( int start, int end )
{
    int i;
    int j;
    int prime;
    int total_part = 0;

    for (i = start; i <= end; i++)
    {
        if (i < 2) continue; 
        prime = 1;

        int limit = (int)sqrt(i);
        for (j = 2; j <= limit; j++) 
        {
            if (i % j == 0)
            {
                prime = 0;
                break;
            }
        }
        if (prime)
        {
            total_part++;
        }
    }
    return total_part;
}

