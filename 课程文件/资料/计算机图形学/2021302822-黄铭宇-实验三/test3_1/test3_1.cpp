#include "stdafx.h"
#include <GL/glut.h>

int angx = 0, angy = 0;

void myDisplay()
{
    glClearColor(0.8, 0.8, 0.8, 1.0); // 背景颜色，灰色
    glClear(GL_COLOR_BUFFER_BIT);
    
    glColor4f(0.0, 0.5, 0.7, 1.0); // 茶壶颜色，蓝绿色
    glRotatef(angy, 0.2, 0.0, 0.0);
    glRotatef(angx, 0.0, 0.2, 0.0);

    // Set the viewport to the lower right quarter of the window
    glViewport(300, 0, 300, 300); // Assuming a window size of 600x600

    // Set the projection matrix to clip the right and lower parts of the teapot
    glMatrixMode(GL_PROJECTION);
    glLoadIdentity();
    glOrtho(-1.2, 0, 0, 1, -2, 2); // Assuming the teapot is centered at (0,0)

    // Draw the teapot
    glutWireTeapot(0.6);

    glFlush();
}

int main(int argc, char* argv[])
{
    glutInit(&argc, argv); //初始化opengl
    glutInitDisplayMode(GLUT_RGB | GLUT_SINGLE); //
    glutInitWindowPosition(200, 200); //窗口位置
    glutInitWindowSize(600, 600); //窗口大小
    glutCreateWindow("polyonTriangle"); //窗口名称

    glutDisplayFunc(myDisplay); //绘制函数
    glutMainLoop();
    return 0;
}
