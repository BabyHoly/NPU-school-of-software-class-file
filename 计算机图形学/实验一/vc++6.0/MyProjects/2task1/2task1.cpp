// 2task1.cpp : Defines the entry point for the console application.
//

#include "stdafx.h"
#include "GL/glut.h"



// 键盘事件处理
void handleKeyboard(unsigned char key, int x, int y) {
    glClear(GL_COLOR_BUFFER_BIT);

    switch (key) {
        case '1':  // 球体线框
			glColor3f(1.0, 0.0, 0.0);  // 红色
            glutWireSphere(0.5, 30, 30);
            break;
        case '2':  // 圆锥线框
            glColor3f(0.0, 1.0, 0.0);  // 绿色
            glPushMatrix();
            glRotatef(180, 1.0, 1.0, 1.0);
            glutWireCone(0.5, 1.0, 30, 30);
            glPopMatrix();
            break;
        case '3':  // 立方体线框
            glColor3f(0.0, 0.0, 1.0);  // 蓝色
			glPushMatrix();
            glRotatef(90, 1.0, 1.0, 1.0);
            glutWireCube(0.5);
            glPopMatrix();
            break;
    }
    glutSwapBuffers();
}

// 鼠标事件处理
void handleMouse(int button, int state, int x, int y) {
    glClear(GL_COLOR_BUFFER_BIT);

    if (state == GLUT_DOWN) {
        if (button == GLUT_LEFT_BUTTON) {
            glColor3f(0.5, 0.0, 0.5);  // 紫色
            glutWireTeapot(0.5);  // 线框茶壶
        } else if (button == GLUT_RIGHT_BUTTON) {
            // 绘制车道线
            glColor3f(1.0, 1.0, 0.0);  // 黄色
			glLineWidth(15.0);
            glBegin(GL_LINES);
            glVertex3f(-1.0, 0.0, 0.0);
            glVertex3f(1.0, 0.0, 0.0);
            glEnd();

            glLineStipple(1, 0xFF00);  // 虚线样式
            glEnable(GL_LINE_STIPPLE);

            glColor3f(1.0, 1.0, 1.0);  // 白色虚线
            glBegin(GL_LINES);
            glVertex3f(-1.0, -0.5, 0.0);
            glVertex3f(1.0, -0.5, 0.0);
            glVertex3f(-1.0, 0.5, 0.0);
            glVertex3f(1.0, 0.5, 0.0);
            glEnd();

            glDisable(GL_LINE_STIPPLE);
			glLineWidth(1.0); // 恢复默认线宽（1.0）
        }
    }
    glutSwapBuffers();
}

void display() {
    glClear(GL_COLOR_BUFFER_BIT);
    glutSwapBuffers();
}

int main(int argc, char** argv) {
    glutInit(&argc, argv);
    glutInitDisplayMode(GLUT_RGB | GLUT_DOUBLE);
    glutInitWindowSize(800, 600);
	glutInitWindowPosition(500,300);
    glutCreateWindow("3D Wireframe Shapes with Mouse and Keyboard Events");

    glutDisplayFunc(display);
    glutKeyboardFunc(handleKeyboard);
    glutMouseFunc(handleMouse);

    glutMainLoop();
    return 0;
}
