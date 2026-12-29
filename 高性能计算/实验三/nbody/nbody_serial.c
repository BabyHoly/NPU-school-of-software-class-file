#include <stdio.h>
#include <stdlib.h>
#include <math.h>

#define G 6.674e-11 // 引力常数

typedef struct {
    double x, y, z; // 位置
    double vx, vy, vz; // 速度
    double m; // 质量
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

void simulate(Particle *particles, int n, double dt, int steps) {
    for (int step = 0; step < steps; ++step) {
        for (int i = 0; i < n; ++i) {
            update_force(&particles[i], particles, n);
        }
        for (int i = 0; i < n; ++i) {
            particles[i].x += particles[i].vx * dt;
            particles[i].y += particles[i].vy * dt;
            particles[i].z += particles[i].vz * dt;
        }
    }
}

int main() {
    int n ;
    scanf("%d",&n); 
    double dt = 0.01; 
    int steps = 100; 

    Particle *particles = malloc(n * sizeof(Particle));
   
for (int i = 0; i < n; ++i) {
    particles[i] = (Particle){rand() % 100, rand() % 100, rand() % 100, 0, 0, 0, 1};
}
simulate(particles, n, dt, steps);
free(particles);
return 0;
}

