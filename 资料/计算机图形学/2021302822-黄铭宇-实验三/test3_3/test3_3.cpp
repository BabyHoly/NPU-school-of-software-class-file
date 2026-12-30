// test3_3.cpp : Defines the entry point for the console application.
//

#include "stdafx.h"
#include <GL/glut.h>
#include <cmath>

float ballX = -1.0f;
float cubeX = -1.0f;
float ballSpeed = 0.02f;
float cubeSpeed = 0.02f;

void drawSphere(float x, float y) {
    glPushMatrix();
    glColor3f(1.0f, 0.0f, 0.0f);  // 球的颜色为红色
    glTranslatef(x, y, 0.0f);
    glutSolidSphere(0.05, 20, 20);  // 绘制实心球，半径缩小
    glPopMatrix();
}

void drawCube(float x, float y) {
    glPushMatrix();
    glColor3f(0.0f, 0.0f, 1.0f);  // 立方体的颜色为蓝色
    glTranslatef(x, y, 0.0f);
    glutSolidCube(0.1);  // 绘制实心立方体，边长缩小
    glPopMatrix();
}

void display() {
    glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);
    glLoadIdentity();

    // 绘制球沿正弦曲线水平运动
    drawSphere(ballX, 0.25 * sin(ballX));

    // 绘制立方体沿抛物线运动
    drawCube(cubeX, 0.25 * cubeX * cubeX);

    glutSwapBuffers();
}

void update(int value) {
    // 更新球和立方体的位置
    ballX += ballSpeed;
    cubeX += cubeSpeed;

    // 反弹条件，碰到窗口边缘时速度取反
    if (ballX > 1.0 || ballX < -1.0) {
        ballSpeed = -ballSpeed;
    }

    if (cubeX > 1.0 || cubeX < -1.0) {
        cubeSpeed = -cubeSpeed;
    }

    glutPostRedisplay();
    glutTimerFunc(16, update, 0);  // 设置每16毫秒更新一次
}

int main(int argc, char** argv) {
    glutInit(&argc, argv);
    glutInitDisplayMode(GLUT_DOUBLE | GLUT_RGB | GLUT_DEPTH);
    glutCreateWindow("OpenGL Animation");

    glEnable(GL_DEPTH_TEST);

    glutDisplayFunc(display);
    glutTimerFunc(25, update, 0);  // 设置每25毫秒更新一次
    glutMainLoop();

    return 0;
}
