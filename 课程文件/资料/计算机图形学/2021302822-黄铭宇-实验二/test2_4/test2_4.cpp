#include "stdafx.h"
#include <windows.h>
#include <GL/glut.h>
#include <cmath>

void display()
{
    glClear(GL_COLOR_BUFFER_BIT);

    // 将屏幕均分为四个区域
    int screenWidth = glutGet(GLUT_WINDOW_WIDTH);
    int screenHeight = glutGet(GLUT_WINDOW_HEIGHT);

    // 绘制左下区域的半圆形状的球
    glColor3f(0.0, 0.0, 1.0);
    glPushMatrix();
    glTranslatef(-0.5, -1, 0.0); // 设置球体中心位置在左下区域
    glBegin(GL_POLYGON);
    for (int i = 0; i <= 180; ++i)
    {
        float angle = i * 3.14159265 / 180.0;
        float x = 0.5 * cos(angle);
        float y = 0.5 * sin(angle);
        glVertex2f(x, y);
    }
    glEnd();
    glPopMatrix();

    glFlush();
}



int main(int argc, char** argv)
{
    glutInit(&argc, argv);
    glutInitDisplayMode(GLUT_SINGLE | GLUT_RGB);
    glutInitWindowSize(500, 500);
    glutCreateWindow("OpenGL Console Application");

    glutDisplayFunc(display);
    

    glutMainLoop();
    return 0;
}
