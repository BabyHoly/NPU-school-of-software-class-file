// 2task2.cpp : Defines the entry point for the console application.
//

#include "stdafx.h"
#include <GL/glut.h>
#include <cmath>

const float M_PI = 3.14159265359;
const float radius = 0.5f; // 圆的半径
const float angleDegrees = 60.0f; // 旋转角度（度）

// 显示函数
void display() {
    glClearColor(1.0f,1.0f,1.0f,1.0f);
	glClear(GL_COLOR_BUFFER_BIT);
	

	    // 将角度转换为弧度
    float angleRadians = angleDegrees * M_PI / 180.0f;

    // 计算新的坐标
    float x = radius * cos(angleRadians); // x 坐标
    float y = radius * sin(angleRadians); // y 坐标

    // 平移并绘制立方体
    glPushMatrix();
	glColor3f(1.0f,0.0f,0.0f);
	    // 移动到新的位置
    glTranslatef(x, y, 0.0f);
    glScalef(2.0f, 2.0f, 2.0f); // 将立方体放大2倍
    glutWireCube(0.1f);        // 绘制边长0.1的线框立方体
    glPopMatrix();

    glFlush();
}


// 主函数
int main(int argc, char** argv) {
    glutInit(&argc, argv);
    glutInitDisplayMode(GLUT_RGB | GLUT_SINGLE);
    glutInitWindowSize(600, 600);
	glutInitWindowPosition(500,300);
    glutCreateWindow("旋转和缩放的立方体");

    glutDisplayFunc(display);

    glutMainLoop();
    return 0;
}


