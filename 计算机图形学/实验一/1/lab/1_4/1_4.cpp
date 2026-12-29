#include "stdafx.h"
#include "GL/glut.h"

void drawrobot() {
    // 绘制身体
    glColor3f(0.588f, 0.667f, 0.745f); 
    glPushMatrix();
    glTranslatef(0.0f, 0.0f, 0.0f); 
    glScalef(0.8f, 1.5f, 0.5f); 
    glutSolidCube(1.0); 
    glPopMatrix();

    // 绘制头部
    glColor3f(0.784f, 0.784f, 0.784f); 
    glPushMatrix();
    glTranslatef(0.0f, 1.0f, 0.0f); 
    glScalef(0.8f, 0.5f, 0.5f); 
    glutSolidCube(0.8); 
    glPopMatrix();

    // 绘制天线
    glColor3f(0.392f, 0.392f, 0.392f); 
    glPushMatrix();
    glTranslatef(-0.15f, 1.3f, 0.0f); 
    glScalef(0.1f, 0.5f, 0.1f);
    glutSolidCube(0.5); 
    glPopMatrix();

    glPushMatrix();
    glTranslatef(0.15f, 1.3f, 0.0f); 
    glScalef(0.1f, 0.5f, 0.1f);
    glutSolidCube(0.5); 
    glPopMatrix();

    // 绘制眼睛
    glColor3f(1.0f, 1.0f, 1.0f); 
    glPushMatrix();
    glTranslatef(-0.1f, 1.0f, 0.35f); 
    glutSolidSphere(0.1, 20, 20);
    glPopMatrix();

    glPushMatrix();
    glTranslatef(0.1f, 1.0f, 0.35f); 
    glutSolidSphere(0.1, 20, 20); 
    glPopMatrix();

    // 绘制鼻子
    glColor3f(0.784f, 0.588f, 0.588f); 
    glPushMatrix();
    glTranslatef(0.0f, 0.9f, 0.35f); 
    glutSolidSphere(0.05, 20, 20); 
    glPopMatrix();

    // 绘制嘴巴
    glColor3f(0.588f, 0.588f, 0.588f); 
    glPushMatrix();
    glTranslatef(0.0f, 0.85f, 0.35f); 
    glScalef(0.3f, 0.1f, 1.0f); 
    glutSolidSphere(0.1, 20, 20); 
    glPopMatrix();

    // 左臂
    glColor3f(0.784f, 0.588f, 0.588f); 
    glPushMatrix();
    glTranslatef(-0.55f, 0.5f, 0.0f); 
    glScalef(0.2f, 0.8f, 0.2f);
    glutSolidCube(0.5); 
    glPopMatrix();

    // 右臂
    glPushMatrix();
    glTranslatef(0.55f, 0.5f, 0.0f); 
    glScalef(0.2f, 0.8f, 0.2f);
    glutSolidCube(0.5); 
    glPopMatrix();

    // 左腿
    glColor3f(0.588f, 0.588f, 0.784f); 
    glPushMatrix();
    glTranslatef(-0.2f, -0.75f, 0.0f); 
    glScalef(0.2f, 1.0f, 0.2f);
    glutSolidCube(0.5); 
    glPopMatrix();

    // 右腿
    glPushMatrix();
    glTranslatef(0.2f, -0.75f, 0.0f); 
    glScalef(0.2f, 1.0f, 0.2f);
    glutSolidCube(0.5); 
    glPopMatrix();
}

// 绘制桌子
void drawTable() {
    glColor3f(0.8f, 0.52f, 0.25f); 
    glPushMatrix();
    glTranslatef(-1.5f, -0.5f, 0.0f); 
    glScalef(1.9f, 0.1f, 1.0f); 
    glutSolidCube(1.0);
    glPopMatrix();

    // 桌腿
    float legHeight = -1.25f;
    glPushMatrix();
    glTranslatef(-2.2f, legHeight, 0.75f); 
    glScalef(0.1f, 1.5f, 0.1f); 
    glutSolidCube(1.0);
    glPopMatrix();

    glPushMatrix();
    glTranslatef(-2.2f, legHeight, -0.75f); 
    glScalef(0.1f, 1.5f, 0.1f);
    glutSolidCube(1.0);
    glPopMatrix();

    glPushMatrix();
    glTranslatef(-0.8f, legHeight, 0.75f); 
    glScalef(0.1f, 1.5f, 0.1f);
    glutSolidCube(1.0);
    glPopMatrix();

    glPushMatrix();
    glTranslatef(-0.8f, legHeight, -0.75f); 
    glScalef(0.1f, 1.5f, 0.1f);
    glutSolidCube(1.0);
    glPopMatrix();
}

// 绘制茶壶
void drawTeapot() {
    glColor3f(1.0f, 0.0f, 1.0f); 
    glPushMatrix();
    glTranslatef(-1.5f, -0.3f, 0.0f); 
    glutWireTeapot(0.2); 
    glPopMatrix();
}

// 显示函数
void display() {
    glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT); 
    glLoadIdentity(); 

    
    glTranslatef(0.0f, 0.0f, -5.0f);

    drawrobot();
    drawTable(); 
    drawTeapot(); 

    glFlush();
    glutSwapBuffers(); 
}

void init() {
    glEnable(GL_DEPTH_TEST); 
    glClearColor(1.0f, 1.0f, 1.0f, 0.0f); 

    glMatrixMode(GL_PROJECTION);
    glLoadIdentity();
    gluPerspective(45.0f, 800.0f / 600.0f, 0.1f, 100.0f); 
    glMatrixMode(GL_MODELVIEW);
}

int main(int argc, char** argv) {
    glutInit(&argc, argv); 
    glutInitDisplayMode(GLUT_DOUBLE | GLUT_RGB | GLUT_DEPTH); 
    glutInitWindowSize(1000, 600); 
    glutCreateWindow("lab"); 
    init(); // 初始化OpenGL
    glutDisplayFunc(display); 
    glutMainLoop(); 
return 0;
}
