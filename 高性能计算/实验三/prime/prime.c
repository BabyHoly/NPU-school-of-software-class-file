#include <stdlib.h>
#include <stdio.h>
#include <mpi.h>

int prime_part ( int id, int p, int n );

int main ( int argc, char *argv[] )
{
    int id;
    int p;
    int n = 100000; 
    int total;
    int total_part;

    MPI_Init(&argc, &argv);

    MPI_Comm_size(MPI_COMM_WORLD, &p);
    MPI_Comm_rank(MPI_COMM_WORLD, &id);

    if (argc > 1) {
        n = atoi(argv[1]);
    }

    double start_time = MPI_Wtime();

    total_part = prime_part(id, p, n);

    MPI_Reduce(&total_part, &total, 1, MPI_INT, MPI_SUM, 0, MPI_COMM_WORLD);

    if (id == 0) {
        double end_time = MPI_Wtime();
        printf("Between 2 and %d, there are %d primes\n", n, total);
        printf("Execution time: %f seconds\n", end_time - start_time);
    }

    MPI_Finalize();
    return 0;
}

int prime_part ( int id, int p, int n )
{
    int i;
    int j;
    int prime;
    int total_part = 0;

    for (i = 2 + id; i <= n; i = i + p)
    {
        prime = 1;

        for (j = 2; j * j <= i; j++) 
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

