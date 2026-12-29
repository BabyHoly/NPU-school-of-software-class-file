// 2task3.cpp : Defines the entry point for the console application.
//

#include "stdafx.h"
#include "GL/glut.h"

void display() {
	glClearColor(1.0f,1.0f,1.0f,1.0f); 
    glClear(GL_COLOR_BUFFER_BIT);  // 清除颜色缓冲

    // 绘制旋转和平移的紫色茶壶
    glPushMatrix(); // 保存当前矩阵
    glColor3f(0.5f, 0.0f, 0.5f); // 设置颜色为紫色
    glTranslatef(0.5f, 0.0f, 0.0f); // 向右平移0.5
    glRotatef(-60, 0.0f, 0.0f, 1.0f); // 顺时针旋转60度（沿Z轴）
    glutSolidTeapot(0.1); // 绘制半径为0.1的茶壶
    glPopMatrix(); // 恢复矩阵

    // 绘制向上平移的球体
    glPushMatrix(); // 保存当前矩阵
    glColor3f(1.0f, 0.0f, 0.0f); // 设置颜色为红色
    glTranslatef(0.0f, 0.2f, 0.0f); // 向上平移0.2
    glutSolidSphere(0.1, 50, 50); // 绘制半径为0.1的球体
    glPopMatrix(); // 恢复矩阵

    glFlush();
}

int main(int argc, char** argv) {
    glutInit(&argc, argv);
    glutInitDisplayMode(GLUT_RGB | GLUT_SINGLE);
    glutInitWindowSize(600, 600);
	glutInitWindowPosition(500,300);
    glutCreateWindow("茶壶与球体平移旋转");
    glutDisplayFunc(display); // 注册显示回调函数
    glutMainLoop(); // 进入主循环

    return 0;
}

