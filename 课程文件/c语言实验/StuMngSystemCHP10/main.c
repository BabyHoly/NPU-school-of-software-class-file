/************************************************************
*  File：      main.c
*  Function:   本文件是程序的入口，只有一个主函数。
*  Author：    ZhangLijun
*  UpdateDate: 2022-12-01
*  Copyright： ZhangLijun@NPU-CS 2022
*************************************************************/

#include <stdio.h>
#include "menu.h"

int main()
{
    //初始化用于保存所有学生信息的链表
    StudentInfoNode * studentList = NULL;
    //调用菜单处理函数，启动程序
    processMenu(studentList);
    return 0;
}
