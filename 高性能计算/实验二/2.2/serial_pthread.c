#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <stdbool.h>
#include <sys/time.h>
#include <ctype.h>
#include <pthread.h>

#define NUM_THREADS 16

typedef struct {
    int totalWords;
    int totalEvenWords;
    int totalOddWords;
} WordCounts;

typedef struct {
    char *filename;
    off_t start_pos;
    off_t end_pos;
} TaskData;

WordCounts global_counts = {0, 0, 0};
pthread_mutex_t mutex = PTHREAD_MUTEX_INITIALIZER;

WordCounts GetWordAndLetterCount(const char *Line) {
    WordCounts wc = {0, 0, 0};
    int letterCount = 0;
    bool inWord = false;

    for (size_t i = 0; Line[i] != '\0'; ++i) {
        if (isalpha(Line[i])) {
            letterCount++;
            inWord = true;
        } else if (inWord) {
            wc.totalWords++;
            if (letterCount % 2 == 0) {
                wc.totalEvenWords++;
            } else {
                wc.totalOddWords++;
            }
            letterCount = 0;
            inWord = false;
        }
    }

    if (inWord) {
        wc.totalWords++;
        if (letterCount % 2 == 0) {
            wc.totalEvenWords++;
        } else {
            wc.totalOddWords++;
        }
    }

    return wc;
}

void *ProcessFileBlock(void *arg) {
    TaskData *data = (TaskData *)arg;
    WordCounts local_counts = {0, 0, 0};
    char buffer[1024];
    FILE *fd = fopen(data->filename, "r");
    if (!fd) {
        perror("Failed to open file in thread");
        pthread_exit(NULL);
    }

    fseek(fd, data->start_pos, SEEK_SET);

    while (ftell(fd) < data->end_pos && fgets(buffer, sizeof(buffer), fd)) {
        WordCounts wc = GetWordAndLetterCount(buffer);
        local_counts.totalWords += wc.totalWords;
        local_counts.totalEvenWords += wc.totalEvenWords;
        local_counts.totalOddWords += wc.totalOddWords;
    }

    fclose(fd);

    pthread_mutex_lock(&mutex);
    global_counts.totalWords += local_counts.totalWords;
    global_counts.totalEvenWords += local_counts.totalEvenWords;
    global_counts.totalOddWords += local_counts.totalOddWords;
    pthread_mutex_unlock(&mutex);

    pthread_exit(NULL);
}

int main() {
    const char *filename = "./InFile1.txt";
    FILE *fd = fopen(filename, "r");
    if (!fd) {
        perror("Failed to open file");
        return EXIT_FAILURE;
    }

    struct timeval TimeStampStart, TimeStampStop;
    double ExeTime;
    gettimeofday(&TimeStampStart, NULL);

    fseek(fd, 0L, SEEK_END);
    off_t fileSize = ftell(fd);
    fseek(fd, 0L, SEEK_SET);

    pthread_t threads[NUM_THREADS];
    TaskData tasks[NUM_THREADS];

    for (int i = 0; i < NUM_THREADS; ++i) {
        tasks[i].filename = (char *)filename;
        tasks[i].start_pos = (fileSize / NUM_THREADS) * i;
        tasks[i].end_pos = (i == NUM_THREADS - 1) ? fileSize : (fileSize / NUM_THREADS) * (i + 1);

        if (pthread_create(&threads[i], NULL, ProcessFileBlock, &tasks[i]) != 0) {
            perror("Failed to create thread");
            fclose(fd);
            return EXIT_FAILURE;
        }
    }

    for (int i = 0; i < NUM_THREADS; ++i) {
        pthread_join(threads[i], NULL);
    }

    gettimeofday(&TimeStampStop, NULL);
    ExeTime = (double)(TimeStampStop.tv_sec - TimeStampStart.tv_sec) +
              (double)(TimeStampStop.tv_usec - TimeStampStart.tv_usec) * 1e-6;

    fclose(fd);

    printf("Total Words = %8d\n", global_counts.totalWords);
    printf("Total Even Words = %7d\nTotal Odd Words = %7d\n", global_counts.totalEvenWords, global_counts.totalOddWords);
    printf("The time to count words was %f seconds\n", ExeTime);

    pthread_mutex_destroy(&mutex);
    return 0;
}
