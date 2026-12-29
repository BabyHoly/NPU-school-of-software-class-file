#include <mpi.h>
#include <stdio.h>
#include <stdlib.h>
#include <math.h>

#define G 6.674e-11 
#define STEPS 100   

typedef struct {
    double x, y, z; 
    double vx, vy, vz; 
    double m; 
} Particle;

void update_force(Particle *p, Particle *particles, int n) {
    for (int j = 0; j < n; j++) {
        if (j != p - particles) {
            double dx = particles[j].x - p->x;
            double dy = particles[j].y - p->y;
            double dz = particles[j].z - p->z;
            double r = sqrt(dx*dx + dy*dy + dz*dz);
            double f = G * p->m * particles[j].m / (r*r);
            double fx = f * dx / r;
            double fy = f * dy / r;
            double fz = f * dz / r;
            p->vx += fx / p->m;
            p->vy += fy / p->m;
            p->vz += fz / p->m;
        }
    }
}

void simulate(Particle *local_particles, int local_n, Particle *all_particles, int n, double dt) {
    for (int step = 0; step < STEPS; ++step) {
        for (int i = 0; i < local_n; ++i) {
            update_force(&local_particles[i], all_particles, n);
        }
        for (int i = 0; i < local_n; ++i) {
            local_particles[i].x += local_particles[i].vx * dt;
            local_particles[i].y += local_particles[i].vy * dt;
            local_particles[i].z += local_particles[i].vz * dt;
        }
    }
}

int main(int argc, char **argv) {
    MPI_Init(&argc, &argv);

    int world_size, world_rank;
    MPI_Comm_size(MPI_COMM_WORLD, &world_size);
    MPI_Comm_rank(MPI_COMM_WORLD, &world_rank);

    if (argc != 3) {
        if (world_rank == 0) {
            fprintf(stderr, "Usage: %s <total_particles> <particles_per_process>\n", argv[0]);
        }
        MPI_Finalize();
        return 1;
    }

    int n = atoi(argv[1]); 
    int local_n = atoi(argv[2]); 
    double dt = 0.01; // 时间步长

    Particle *local_particles = malloc(local_n * sizeof(Particle));
    Particle *all_particles = malloc(n * sizeof(Particle));
    
    for (int i = 0; i < local_n; ++i) {
        local_particles[i] = (Particle){rand() % 100, rand() % 100, rand() % 100, 0, 0, 0, 1};
    }
    
    MPI_Allgather(local_particles, local_n, MPI_DOUBLE, all_particles, local_n, MPI_DOUBLE, MPI_COMM_WORLD);
   
    simulate(local_particles, local_n, all_particles, n, dt);

    free(local_particles);
    free(all_particles);

    MPI_Finalize();
    return 0;
}

