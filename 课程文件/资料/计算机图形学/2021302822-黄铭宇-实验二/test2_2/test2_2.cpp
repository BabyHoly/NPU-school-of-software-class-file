#include "stdafx.h"
#include <GL/glut.h>

int angx = 0, angy = 0;
GLfloat translateX = 0.0, translateY = 0.0;
GLfloat scaleValue = 1.0;

void myDisplay()
{
    glClearColor(1.0, 1.0, 1.0, 1.0);
    glClear(GL_COLOR_BUFFER_BIT);
    glColor4f(1.0, 0.75, 0.0, 0.0);

    glPushMatrix(); // 保存当前矩阵状态

    glTranslatef(translateX, translateY, 0.0); // 平移
    glRotatef(angy, 0.0, 1.0, 0.0); // 旋转
    glRotatef(angx, 1.0, 0.0, 0.0); // 旋转
    glScalef(scaleValue, scaleValue, scaleValue); // 缩放

    glutWireTeapot(0.6);

    glPopMatrix(); // 恢复之前保存的矩阵状态

    glFlush(); // 缓存推送到屏幕
}

void myKeyBoard(unsigned char key, int x, int y)
{
    switch (key)
    {
    case 'w': angy++; break;
    case 's': angy--; break;
    case 'a': angx++; break;
    case 'd': angx--; break;
    case 'i': translateY += 0.1; break; // 上移
    case 'k': translateY -= 0.1; break; // 下移
    case 'j': translateX -= 0.1; break; // 左移
    case 'l': translateX += 0.1; break; // 右移
    case 'u': scaleValue += 0.1; break; // 放大
    case 'o': scaleValue -= 0.1; break; // 缩小
    }

    glutPostRedisplay(); // 重新执行myDisplay方法
}

int main(int argc, char* argv[])
{
    glutInit(&argc, argv); // 初始化opengl
    glutInitDisplayMode(GLUT_RGB | GLUT_SINGLE); //
    glutInitWindowPosition(200, 200); // 窗口位置
    glutInitWindowSize(600, 600); // 窗口大小
    glutCreateWindow("polyonTriangle"); // 窗口名称

    glutDisplayFunc(myDisplay); // 绘制函数
    glutKeyboardFunc(myKeyBoard);
    glutMainLoop();
    return 0;
}
