// 2task4.cpp : Defines the entry point for the console application.
//

#include "stdafx.h"
#include "GL/glut.h"

void display() {
	glClearColor(1.0f,1.0f,1.0f,1.0f); 
	glClear(GL_COLOR_BUFFER_BIT);
	glColor3f(1.0,0.0,0.0);
	glutSolidTeapot(0.5);
	glFlush();
}


void reshape(int width, int height) {
    glViewport(0, 0, width/2, height/2);
	glMatrixMode(GL_PROJECTION);
	glLoadIdentity();
	gluOrtho2D(-1.0, 1.0, 0.0, 1.0); // y÷·∑∂Œß¥” 0 µΩ 1.0
}
int main(int argc, char** argv) {
    glutInit(&argc, argv);
    glutInitDisplayMode(GLUT_RGBA|GLUT_SINGLE);
	glutInitWindowPosition(500,300);
    glutInitWindowSize(800, 600);
    glutCreateWindow("Teapot in the Lower Left Corner");
    glutDisplayFunc(display);
	glutReshapeFunc(reshape);
    glutMainLoop();
    return 0;
}
