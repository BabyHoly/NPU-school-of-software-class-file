#include <stdlib.h>
#include <sys/time.h>
#include <omp.h>
#include <time.h>
#include <stdio.h>

#define BLOCK_SIZE 500

int main(){
    struct timeval TimeStampStart, TimeStampStop;
    double ExeTime;
    unsigned int iter = 200000000;
    double pi;
    double dUnderCurve = 0.0;

    gettimeofday(&TimeStampStart, NULL);

    omp_set_num_threads(16);

    #pragma omp parallel reduction(+:dUnderCurve) shared(iter)
    {
        unsigned int seed = (unsigned int)time(NULL) + omp_get_thread_num();
        double local_dUnderCurve = 0.0;  

        for(int j = 0; j < iter / BLOCK_SIZE; j++) {
            #pragma omp for schedule(static)
            for (int i = 0; i < BLOCK_SIZE; i++) {
                double x = (double)rand_r(&seed) / RAND_MAX;
                double y = (double)rand_r(&seed) / RAND_MAX;
                if (x * x + y * y <= 1.0) {
                    local_dUnderCurve++;
                }
            }
        }

        #pragma omp atomic
        dUnderCurve += local_dUnderCurve;
    }

    pi = dUnderCurve / (double)iter * 4;

    gettimeofday(&TimeStampStop, NULL);
    ExeTime = (double)(TimeStampStop.tv_sec - TimeStampStart.tv_sec) +
              (double)(TimeStampStop.tv_usec - TimeStampStart.tv_usec) * 1e-6;

    printf("pi = %10.9f\n", pi);
    printf("The time to calculate PI was %f seconds\n", ExeTime);

    return 0;
}

