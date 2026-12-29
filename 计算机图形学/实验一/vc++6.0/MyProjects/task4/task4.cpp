// task4.cpp : Defines the entry point for the console application.
//

#include "stdafx.h"
#include "GL/glut.h"

// 绘制机器人的头部
void drawHead() {
    glColor3f(1.0f, 0.8f, 0.6f); // 机器人的皮肤颜色
    glPushMatrix();
    glTranslatef(0.0f, 1.5f, 0.0f); // 移动到头部位置
    glScalef(1.0f, 0.8f, 1.0f); // 调整头部比例
    glutSolidSphere(0.5, 20, 20); // 绘制头部
    glPopMatrix();

    // 绘制眼睛
    glColor3f(0.0f, 0.0f, 0.0f); // 眼睛的颜色
    glPushMatrix();
    glTranslatef(-0.15f, 1.5f, 0.4f); // 左眼位置
    glutSolidSphere(0.08, 20, 20); // 左眼
    glTranslatef(0.3f, 0.0f, 0.0f); // 右眼位置
    glutSolidSphere(0.08, 20, 20); // 右眼
    glPopMatrix();

    // 绘制鼻子
    glColor3f(1.0f, 0.0f, 0.0f); // 鼻子的颜色
    glPushMatrix();
    glTranslatef(0.0f, 1.4f, 0.5f); // 鼻子位置
    glutSolidCone(0.05, 0.15, 20, 20); // 鼻子
    glPopMatrix();

    // 绘制嘴巴
    glColor3f(0.0f, 0.0f, 0.0f); // 嘴巴的颜色
    glPushMatrix();
    glTranslatef(0.0f, 1.2f, 0.5f); // 嘴巴位置
    glScalef(0.3f, 0.1f, 1.0f); // 扁平化
    glutSolidSphere(0.1, 20, 20); // 嘴巴
    glPopMatrix();
}

// 绘制机器人的身体
void drawBody() {
    glColor3f(0.0f, 0.5f, 1.0f); // 身体的颜色
    glPushMatrix();
    glTranslatef(0.0f, 0.43f, 0.0f); // 身体位置
    glScalef(0.8f, 1.2f, 0.5f); // 身体比例
    glutSolidCube(1.0); // 身体
    glPopMatrix();
}

// 绘制机器人的四肢
void drawLimbs() {
    glColor3f(1.0f, 0.8f, 0.6f); // 四肢的颜色
    // 左臂
    glPushMatrix();
    glTranslatef(-0.6f, 0.4f, 0.0f); // 左臂位置
    glScalef(0.2f, 0.8f, 0.2f); // 左臂比例
    glutSolidCube(1.0);
    glPopMatrix();

    // 右臂
    glPushMatrix();
    glTranslatef(0.6f, 0.4f, 0.0f); // 右臂位置
    glScalef(0.2f, 0.8f, 0.2f); // 右臂比例
    glutSolidCube(1.0);
    glPopMatrix();

    // 左腿
    glPushMatrix();
    glTranslatef(-0.3f, -0.7f, 0.0f); // 左腿位置
    glScalef(0.5f, 1.0f, 0.2f); // 左腿比例
    glutSolidCube(1.0);
    glPopMatrix();

    // 右腿
    glPushMatrix();
    glTranslatef(0.3f, -0.7f, 0.0f); // 右腿位置
    glScalef(0.5f, 1.0f, 0.2f); // 右腿比例
    glutSolidCube(1.0);
    glPopMatrix();
}

// 绘制桌子
void drawTable() {
    glColor3f(0.8f, 0.52f, 0.25f); // 桌子的颜色
    // 桌面
    glPushMatrix();
    glTranslatef(1.5f, -0.5f, 0.0f); // 桌面位置
    glScalef(1.5f, 0.1f, 1.0f); // 桌面比例
    glutSolidCube(1.0);
    glPopMatrix();

    // 桌腿
    // 第一条桌腿
    glPushMatrix();
    glTranslatef(1.5f - 0.70f, -1.0f, 0.75f); // 左前腿位置
    glScalef(0.1f, 1.0f, 0.1f); // 桌腿比例
    glutSolidCube(1.0);
    glPopMatrix();

    // 第二条桌腿
    glPushMatrix();
    glTranslatef(1.5f - 0.7f, -1.0f, -0.75f); // 左后腿位置
    glScalef(0.1f, 1.0f, 0.1f); // 桌腿比例
    glutSolidCube(1.0);
    glPopMatrix();

    // 第三条桌腿
    glPushMatrix();
    glTranslatef(1.5f + 0.6f, -1.0f, 0.75f); // 右前腿位置
    glScalef(0.1f, 1.0f, 0.1f); // 桌腿比例
    glutSolidCube(1.0);
    glPopMatrix();

    // 第四条桌腿
    glPushMatrix();
    glTranslatef(1.5f + 0.6f, -1.0f, -0.75f); // 右后腿位置
    glScalef(0.1f, 1.0f, 0.1f); // 桌腿比例
    glutSolidCube(1.0);
    glPopMatrix();
}

// 绘制茶壶
void drawTeapot() {
    glColor3f(0.0f, 1.0f, 0.0f); // 茶壶的颜色
    glPushMatrix();
    glTranslatef(1.5f, -0.3f, 0.0f); // 茶壶位置
    glutWireTeapot(0.2); // 绘制茶壶
    glPopMatrix();
}

// 显示函数
void display() {
    glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT); // 清除颜色和深度缓冲
    glLoadIdentity(); // 重置变换

    // 移动视点
    glTranslatef(0.0f, 0.0f, -5.0f);

    drawHead(); // 绘制头部
    drawBody(); // 绘制身体
    drawLimbs(); // 绘制四肢
    drawTable(); // 绘制桌子
    drawTeapot(); // 绘制茶壶

    glFlush(); // 强制执行
    glutSwapBuffers(); // 交换缓冲
}

// 初始化OpenGL
void init() {
    glEnable(GL_DEPTH_TEST); // 启用深度测试
    glClearColor(1.0f, 1.0f, 1.0f, 0.0f); // 设置背景颜色为白色

    glMatrixMode(GL_PROJECTION);
    glLoadIdentity();
    gluPerspective(45.0f, 800.0f / 600.0f, 0.1f, 100.0f); // 设置透视投影
    glMatrixMode(GL_MODELVIEW);
}

// 主函数
int main(int argc, char** argv) {
    glutInit(&argc, argv); // 初始化GLUT
    glutInitDisplayMode(GLUT_DOUBLE | GLUT_RGB | GLUT_DEPTH); // 设置显示模式
    glutInitWindowSize(800, 600); // 设置窗口大小
    glutCreateWindow("Robot and Table"); // 创建窗口
    init(); // 初始化OpenGL
    glutDisplayFunc(display); // 注册显示回调
    glutMainLoop(); // 进入事件循环
    return 0;
}
