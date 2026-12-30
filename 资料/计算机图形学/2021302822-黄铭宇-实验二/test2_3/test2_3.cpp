#include "stdafx.h"
#include <windows.h>
#include <GL/glut.h>

float squareSize = 0.5;  // 初始正方形大小

void display()
{
    glClear(GL_COLOR_BUFFER_BIT);
    glColor3f(1.0, 0.0, 0.0);
    glBegin(GL_POLYGON);
    glVertex2f(-squareSize, -squareSize);
    glVertex2f(-squareSize, squareSize);
    glVertex2f(squareSize, squareSize);
    glVertex2f(squareSize, -squareSize);
    glEnd();
    glFlush();
}

void reshape(int w, int h)
{
    glViewport(0, 0, w, h);
    glMatrixMode(GL_PROJECTION);
    glLoadIdentity();

    // 保持正方形的纵横比例
    if (w <= h)
        gluOrtho2D(-1.0, 1.0, -1.0 * (GLfloat)h / w, 1.0 * (GLfloat)h / w);
    else
        gluOrtho2D(-1.0 * (GLfloat)w / h, 1.0 * (GLfloat)w / h, -1.0, 1.0);

    glMatrixMode(GL_MODELVIEW);
}

void keyboard(unsigned char key, int x, int y)
{
    switch (key)
    {
    case 'a':
        squareSize *= 0.9;  // 缩小
        break;
    case 'd':
        squareSize *= 1.1;  // 放大
        break;
    case 27:  // ASCII code for 'Esc'
        exit(0);
        break;
    }

    glutPostRedisplay();
}

void mouse(int button, int state, int x, int y)
{
    if (button == GLUT_LEFT_BUTTON && state == GLUT_DOWN)
    {
        squareSize *= 0.9;  // 鼠标左键点击，缩小
    }
    else if (button == GLUT_RIGHT_BUTTON && state == GLUT_DOWN)
    {
        squareSize *= 1.1;  // 鼠标右键点击，放大
    }

    glutPostRedisplay();
}

int main(int argc, char** argv)
{
    glutInit(&argc, argv);
    glutInitDisplayMode(GLUT_SINGLE | GLUT_RGB);
    glutInitWindowSize(500, 500);
    glutCreateWindow("OpenGL Console Application");

    glutDisplayFunc(display);
    glutReshapeFunc(reshape);
    glutKeyboardFunc(keyboard);
    glutMouseFunc(mouse);

    glutMainLoop();
    return 0;
}
