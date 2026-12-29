#include "stdafx.h"
#include <GL/glut.h>
#include <cmath>

// 如果编译器不识别 M_PI，就定义它
#ifndef M_PI
#define M_PI 3.14159265358979323846
#endif

// 全局变量
float ballX = 0.0f, ballY = 0.0f, ballZ = 0.0f;
float angle = 0.0f;
float cameraAngleX = 0.0f, cameraAngleY = 0.0f;

// 初始化设置
void initializeGL() {
    glEnable(GL_DEPTH_TEST);
    glEnable(GL_LIGHTING);
    glEnable(GL_LIGHT0);

    GLfloat ambientLight[] = { 0.2f, 0.2f, 0.2f, 1.0f };
    glLightModelfv(GL_LIGHT_MODEL_AMBIENT, ambientLight);

    glEnable(GL_COLOR_MATERIAL);
    glColorMaterial(GL_FRONT, GL_DIFFUSE);

    glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
}

void drawBox() {
    glColor3f(0.7f, 0.7f, 0.7f);

    // 底部
    glPushMatrix();
    glTranslatef(0.0f, -1.0f, 0.0f);
    glScalef(1.0f, 0.1f, 1.0f);
    glutSolidCube(2.0);
    glPopMatrix();

    // 顶部
    glPushMatrix();
    glTranslatef(0.0f, 1.0f, 0.0f);
    glScalef(1.0f, 0.1f, 1.0f);
    glutSolidCube(2.0);
    glPopMatrix();

    // 左侧
    glPushMatrix();
    glTranslatef(-1.0f, 0.0f, 0.0f);
    glRotatef(90.0f, 0.0f, 1.0f, 0.0f);
    glScalef(1.0f, 1.0f, 0.1f);
    glutSolidCube(2.0);
    glPopMatrix();

    // 右侧
    glPushMatrix();
    glTranslatef(1.0f, 0.0f, 0.0f);
    glRotatef(90.0f, 0.0f, 1.0f, 0.0f);
    glScalef(1.0f, 1.0f, 0.1f);
    glutSolidCube(2.0);
    glPopMatrix();

    // 后侧
    glPushMatrix();
    glTranslatef(0.0f, 0.0f, -1.0f);
    glScalef(1.0f, 1.0f, 0.1f);
    glutSolidCube(2.0);
    glPopMatrix();
}

// 更新球体位置
void updateSphere() {
    angle += 0.005f;
    if (angle > 2 * M_PI) {
        angle -= 2 * M_PI;
    }

    ballX = sin(angle) * 0.7f;
    ballY = cos(angle) * sin(angle) * 0.7f;
    ballZ = 0.7f;
}

// 鼠标移动回调函数
void onMouseMove(int x, int y) {
    cameraAngleX = (x - 400) * 0.2f;
    cameraAngleY = (y - 300) * 0.2f;
}

// 渲染场景
void renderScene() {
    glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);
    glLoadIdentity();

    glRotatef(cameraAngleY, 1.0f, 0.0f, 0.0f);
    glRotatef(cameraAngleX, 0.0f, 1.0f, 0.0f);
    gluLookAt(0.0f, 0.0f, 3.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f);

    updateSphere();

    glEnable(GL_LIGHT1);
    GLfloat lightColor[] = { 1.0f, 0.4f, 0.4f, 1.0f }; // 增强光源颜色
    GLfloat lightPos[] = { ballX, ballY, ballZ, 1.0f };
    glLightfv(GL_LIGHT1, GL_DIFFUSE, lightColor);
    glLightfv(GL_LIGHT1, GL_POSITION, lightPos);

    glColor3f(1.0f, 0.3f, 0.3f);
    glPushMatrix();
    glTranslatef(ballX, ballY, ballZ);
    glutSolidSphere(0.1f, 20, 20);
    glPopMatrix();

    drawBox();

    glutSwapBuffers();
}

// 窗口大小改变时调用的函数
void onWindowReshape(int w, int h) {
    glViewport(0, 0, w, h);
    glMatrixMode(GL_PROJECTION);
    glLoadIdentity();
    gluPerspective(60.0f, (GLfloat)w / (GLfloat)h, 1.0f, 100.0f);
    glMatrixMode(GL_MODELVIEW);
}

// 主函数
int main(int argc, char** argv) {
    glutInit(&argc, argv);
    glutInitDisplayMode(GLUT_DOUBLE | GLUT_RGB | GLUT_DEPTH);
    glutInitWindowSize(800, 600);
    glutCreateWindow("Dynamic Light Source Demo");

    initializeGL();

    glutDisplayFunc(renderScene);
    glutIdleFunc(renderScene);
    glutReshapeFunc(onWindowReshape);
    glutPassiveMotionFunc(onMouseMove);

    glutMainLoop();
    return 0;
}
