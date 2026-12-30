/************************************************************
*  File：      menu.c
*  Function:   本文件中包含了关于菜单的所有函数。
*  Author：    ZhangLijun
*  UpdateDate: 2022-12-01
*  Copyright： ZhangLijun@NPU-CS 2022
*************************************************************/

#include <stdlib.h>
#include <stdio.h>
#include <conio.h>
#include "menu.h"
#include "message.h"
#include "stumng.h"

/******************************************************
*    主菜单处理函数,调用菜单选择函数，根据用户选择，
*  调用不同的函数去处理。
*  参数：
*       studentList：保存所有学生信息的链表
*  返回值：无
******************************************************/
void processMenu(StudentInfoNode * studentList)
{

    int menuItem, subMenuItem;

    while(1)
    {
        menuItem = selectMenu();
        system("cls");
        switch(menuItem)
        {
        case Insert://如果选择的是插入，则开启插入流程
            studentList = insertStudent(studentList);
            break;
        case Delete://如果选择的是删除，则开启删除流程
            studentList = deleteStudent(studentList);
            break;
        case Search://如果选择的是查找，则开启查找流程
            searchStudent(studentList);
            break;
        case Print://如果选择的是打印，则开启打印流程
            printStudentList(studentList);
            break;
        case Load://如果选择的是加载或保存数据，则显示子菜单,让用户选择文件类型
        case Save:
            subMenuItem=selectFileTypeSubMenu();
            if(subMenuItem!=Back)
            {
                if(menuItem==Load)
                {
                    studentList=loadStudent(studentList, subMenuItem);
                }
                else
                {
                    saveStudent(studentList, subMenuItem);
                }
            }
            break;
        case Exit://如果选择的是退出，则直接结束程序
            exit(0);
        }
        printf(PROMPT_RETURN_MAINMENU);
        fflush(stdin);//清除缓冲区中的其它输入，以免影响下次菜单选择
        getch();
        system("cls");
    }
}

/*******************************************************
*  菜单选择函数，输出菜单然后让用户选择相应的功能。
* 如果用户输入的不正确，则让用户重新输入，一直到输入
* 正确的功能编号为止。
*  参数：无。
*  返回值：用户选择的菜单号。
*******************************************************/
 int selectMenu()
{
    void printMenu();
    int menuItem;

    printMenu();

    scanf("%d",&menuItem);
    while(menuItem < Insert || menuItem > Exit)//用户输入不正确，则要求再次输入
    {
        printf(ERR_MENU_NOITEM);
        scanf("%d",&menuItem);
    }

    return menuItem;
}

/*******************************************************
*  打印菜单函数，在屏幕上输出主菜单。
*  参数：无。
*  返回值：无。
*******************************************************/
void printMenu()
{
    printf("\n");
    printf("*************************************\n");
    printf("*          学生信息管理系统         *\n");
    printf("*************************************\n");
    printf(FORMAT_MENU_ITEM, Insert,MENU_ITEM_INSERT);
    printf(FORMAT_MENU_ITEM, Delete, MENU_ITEM_DELETE);
    printf(FORMAT_MENU_ITEM, Search, MENU_ITEM_SEARCH);
    printf(FORMAT_MENU_ITEM, Print, MENU_ITEM_PRINT);
    printf(FORMAT_MENU_ITEM, Load, MENU_ITEM_LOAD);
    printf(FORMAT_MENU_ITEM, Save, MENU_ITEM_SAVE);
    printf(FORMAT_MENU_ITEM, Exit, MENU_ITEM_EXIT);
    printf("=====================================\n");
    printf("\n%s(%d~%d):", MENU_PROMPT_SELECT, Insert, Exit);
}

/*******************************************************
*  打印菜单函数，在屏幕上输出主菜单。
*  参数：无。
*  返回值：无。
*******************************************************/
void printFileTypeSubMenu()
{
    printf("\n");
    printf("************************\n");
    printf("*    请选择文件类型    *\n");
    printf("************************\n");
    printf(FORMAT_MENU_ITEM, Text, SUBMENU_ITEM_TXT);
    printf(FORMAT_MENU_ITEM, Binary, SUBMENU_ITEM_BINARY);
    printf(FORMAT_MENU_ITEM, Back, SUBMENU_ITEM_BACK);
    printf("\n%s(%d~%d):", SUBMENU_PROMPT_SELECT, Text, Back);
}

int selectFileTypeSubMenu()
{
    int subMenuItem;

    printFileTypeSubMenu();

    scanf("%d",&subMenuItem);
    while(subMenuItem < Text || subMenuItem > Back)//用户输入不正确，则要求再次输入
    {
        printf(ERR_SUBMENU_NOITEM);
        scanf("%d",&subMenuItem);
    }

    return subMenuItem;
}
