#include <stdio.h>
#include <sys/time.h>
#include <pthread.h>

const int NumThreads = 3;
long long num_steps = 1000000000;
double step;
double sum = 0.0;
pthread_mutex_t mut;

static void* CalculatePi(void* pArg) {
    int thread_id = *((int*)pArg);
    int start = thread_id * (num_steps / NumThreads);
    int end = (thread_id == NumThreads - 1) ? num_steps : start + (num_steps / NumThreads);
    double local_sum = 0.0;

    for (int i = start; i < end; i++) {
        double x = (i + 0.5) * step;
        local_sum += 4.0 / (1.0 + x * x);
    }

    pthread_mutex_lock(&mut);
    sum += local_sum;
    pthread_mutex_unlock(&mut);

    return NULL;
}

int main(int argc, char* argv[]) {
    struct timeval TimeStampStart, TimeStampStop;
    double ExeTime;
    step = 1.0 / (double)num_steps;

    pthread_mutex_init(&mut, NULL);

    gettimeofday(&TimeStampStart, NULL);

    pthread_t ThreadIDs[NumThreads];
    int thread_ids[NumThreads];
    for (int i = 0; i < NumThreads; i++) {
        thread_ids[i] = i;
        pthread_create(&ThreadIDs[i], NULL, CalculatePi, (void*)&thread_ids[i]);
    }

    for (int i = 0; i < NumThreads; i++) {
        pthread_join(ThreadIDs[i], NULL);
    }

    double pi = sum * step;

    gettimeofday(&TimeStampStop, NULL);

    ExeTime = (double)(TimeStampStop.tv_sec - TimeStampStart.tv_sec) + 
              (double)(TimeStampStop.tv_usec - TimeStampStart.tv_usec) * 1e-6;

    printf("The value of PI is %15.12f\n", pi);
    printf("The time to calculate PI was %f seconds\n", ExeTime);

    pthread_mutex_destroy(&mut);

    return 0;
}
