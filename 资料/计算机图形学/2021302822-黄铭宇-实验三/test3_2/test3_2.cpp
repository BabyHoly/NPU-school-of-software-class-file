#include "stdafx.h"
#include <GL/glut.h>

GLfloat light0_diffuse[] = {1.0, 0.0, 0.0, 1.0}; // 红色光源
GLfloat light1_diffuse[] = {0.0, 1.0, 0.0, 1.0}; // 绿色光源
GLfloat light2_diffuse[] = {0.0, 0.0, 1.0, 1.0}; // 蓝色光源

int angx = 0, angy = 0;
int lastX = 0, lastY = 0;
bool isDragging = false;

void myDisplay()
{
    glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);
    
    glColor4f(0.0, 0.5, 0.7, 1.0); // 茶壶颜色，蓝绿色

    glViewport(150, 150, 300, 300);

    glMatrixMode(GL_PROJECTION);
    glLoadIdentity();
    glOrtho(-1.2, 1.2, -1.2, 1.2, -2, 2);

    glMatrixMode(GL_MODELVIEW);
    glLoadIdentity();
    
    gluLookAt(0.0, 0.0, 1.5, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0); 

    glEnable(GL_LIGHTING);
    glEnable(GL_LIGHT0);
    glEnable(GL_LIGHT1);
    glEnable(GL_LIGHT2);

    GLfloat light0_position[] = {1.0, 1.0, 1.0, 0.0};
    GLfloat light1_position[] = {-1.0, 0.0, 0.0, 0.0};
    GLfloat light2_position[] = {0.0, -1.0, -1.0, 0.0};

    glLightfv(GL_LIGHT0, GL_DIFFUSE, light0_diffuse);
    glLightfv(GL_LIGHT0, GL_POSITION, light0_position);

    glLightfv(GL_LIGHT1, GL_DIFFUSE, light1_diffuse);
    glLightfv(GL_LIGHT1, GL_POSITION, light1_position);

    glLightfv(GL_LIGHT2, GL_DIFFUSE, light2_diffuse);
    glLightfv(GL_LIGHT2, GL_POSITION, light2_position);

    GLfloat mat_diffuse[] = {0.0, 0.5, 0.7, 1.0};
    glMaterialfv(GL_FRONT, GL_DIFFUSE, mat_diffuse);

    glPushMatrix();
    glRotatef(angy, 0.2, 0.0, 0.0);
    glRotatef(angx, 0.0, 0.2, 0.0);
    glutWireTeapot(0.6);
    glPopMatrix();

    glFlush();
}

void onMouseButton(int button, int state, int x, int y)
{
    if (button == GLUT_LEFT_BUTTON && state == GLUT_DOWN)
    {
        lastX = x;
        lastY = y;
        isDragging = true;
    }
    else if (button == GLUT_LEFT_BUTTON && state == GLUT_UP)
    {
        isDragging = false;
    }
}

void onMouseMove(int x, int y)
{
    if (isDragging)
    {
        angx += (x - lastX);
        angy += (y - lastY);
        lastX = x;
        lastY = y;
        glutPostRedisplay();
    }
}

int main(int argc, char* argv[])
{
    glutInit(&argc, argv);
    glutInitDisplayMode(GLUT_RGB | GLUT_SINGLE | GLUT_DEPTH);
    glutInitWindowPosition(200, 200);
    glutInitWindowSize(600, 600);
    glutCreateWindow("带三个光源的茶壶");

    glEnable(GL_DEPTH_TEST);

    glutDisplayFunc(myDisplay);
    glutMouseFunc(onMouseButton);
    glutMotionFunc(onMouseMove);

    glutMainLoop();

    return 0;
}
