#include "stdafx.h"  
#include <GL/glut.h>  
  
int angx = 0, angy = 0;  
  
void Display()  
{  
 glClearColor(1.0, 1.0, 1.0, 1.0); //设置背景颜色  
 glClear(GL_COLOR_BUFFER_BIT);  
 glColor4f(1.0, 0.75, 0.0, 0.0);  
 glRotatef(angy, 0.2, 0.0, 0.0);  
 glRotatef(angx, 0.0, 0.2, 0.0);  
   
 glBegin(GL_LINES);  // 创建一个线段  
 glVertex3f(0.0, 0.0, 0.0);  // 线的起始点  
 glVertex3f(1.0, 1.0, 1.0);  // 线的结束点  
 glEnd();  // 结束线段创建
 
 glutWireTeapot(0.3); //绘制茶壶  
 glFlush();//缓存推送到屏幕  
}  
  
int main(int argc, char* argv[])  
{  
 glutInit(&argc, argv); //初始化opengl  
 glutInitDisplayMode(GLUT_RGB | GLUT_SINGLE); //指定一个RGBA颜色模式的单缓存窗口  
 glutInitWindowPosition(500, 200); //窗口位置  
 glutInitWindowSize(700, 700); //窗口大小  
 glutCreateWindow("display"); //窗口名称  
 glutDisplayFunc(Display); //绘制函数  
 glutMainLoop();  
 return 0;  
}