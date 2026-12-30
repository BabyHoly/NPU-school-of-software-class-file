#include "stdafx.h"
#include <GL/glut.h>

// 角度变量
GLfloat angleEarth = 0.0; // 地球绕太阳旋转的角度
GLfloat angleMoon = 0.0;  // 月亮绕地球旋转的角度

// 光照和材质属性
GLfloat lightPos0[] = {0.0, 0.0, 1.0, 0.0}; // 太阳位置
GLfloat lightPos1[] = {2.0, 0.0, 0.0, 0.0}; // 地球位置

GLfloat ambientLight[] = {0.2, 0.2, 0.2, 1.0};
GLfloat diffuseLight0[] = {0.8, 0.8, 0.8, 1.0}; // 太阳漫反射光
GLfloat diffuseLight1[] = {0.5, 0.5, 0.8, 1.0}; // 地球漫反射光

GLfloat specularLight0[] = {1.0, 1.0, 1.0, 1.0}; // 太阳镜面反射光
GLfloat specularLight1[] = {0.5, 0.5, 1.0, 1.0}; // 地球镜面反射光

GLfloat materialSun[] = {1.0, 1.0, 0.0, 1.0};
GLfloat materialEarth[] = {0.0, 0.0, 1.0, 1.0};
GLfloat materialMoon[] = {0.8, 0.8, 0.8, 1.0};

void init() {
    // 设置背景色和深度缓冲
    glClearColor(0.0, 0.0, 0.0, 0.0);
    glEnable(GL_DEPTH_TEST);

    // 初始化光照
    glEnable(GL_LIGHTING);
    glEnable(GL_LIGHT0);
    glEnable(GL_LIGHT1);

    // 设置光照属性
    glLightfv(GL_LIGHT0, GL_POSITION, lightPos0);
    glLightfv(GL_LIGHT0, GL_AMBIENT, ambientLight);
    glLightfv(GL_LIGHT0, GL_DIFFUSE, diffuseLight0);
    glLightfv(GL_LIGHT0, GL_SPECULAR, specularLight0);

    glLightfv(GL_LIGHT1, GL_POSITION, lightPos1);
    glLightfv(GL_LIGHT1, GL_AMBIENT, ambientLight);
    glLightfv(GL_LIGHT1, GL_DIFFUSE, diffuseLight1);
    glLightfv(GL_LIGHT1, GL_SPECULAR, specularLight1);

    // 设置摄像机
    glMatrixMode(GL_PROJECTION);
    glLoadIdentity();
    int width = 800;
    int height = 600;
    gluPerspective(60.0, (double)width / (double)height, 1.0, 20.0);
    glMatrixMode(GL_MODELVIEW);
}

void display() {
    glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);
    glLoadIdentity();
    gluLookAt(0.0, 0.0, 5.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0);

    // 绘制太阳
    glMaterialfv(GL_FRONT, GL_DIFFUSE, materialSun);
    glutSolidSphere(1.0, 20, 16);

    // 绘制地球
    glPushMatrix();
    glRotatef(angleEarth, 0.0, 1.0, 0.0);
    glTranslatef(2.0, 0.0, 0.0);
    glLightfv(GL_LIGHT1, GL_POSITION, lightPos1); // 更新地球光源位置
    glMaterialfv(GL_FRONT, GL_DIFFUSE, materialEarth);
    glutSolidSphere(0.2, 10, 8);

    // 绘制月亮
    glRotatef(angleMoon, 0.0, 1.0, 0.0);
    glTranslatef(0.5, 0.0, 0.0);
    glMaterialfv(GL_FRONT, GL_DIFFUSE, materialMoon);
    glutSolidSphere(0.05, 10, 8);
    glPopMatrix();

    glutSwapBuffers();
}

void update(int value) {
    angleEarth += 0.2; // 地球绕太阳旋转速度
    if (angleEarth > 360) {
        angleEarth -= 360;
    }

    angleMoon += 0.5; // 月亮绕地球旋转速度
    if (angleMoon > 360) {
        angleMoon -= 360;
    }

    glutPostRedisplay();
    glutTimerFunc(25, update, 0);
}

int main(int argc, char** argv) {
    glutInit(&argc, argv);
    glutInitDisplayMode(GLUT_DOUBLE | GLUT_RGB | GLUT_DEPTH);
    glutInitWindowSize(800, 600);
    glutCreateWindow("3D Solar System Animation with Advanced Lighting");
    init();
    glutDisplayFunc(display);
    glEnable(GL_DEPTH_TEST);
    glutTimerFunc(25, update, 0);
    glutMainLoop();
    return 0;
}
