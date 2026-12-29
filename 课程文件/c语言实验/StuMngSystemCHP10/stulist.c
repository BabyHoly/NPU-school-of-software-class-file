/************************************************************
*  File：      stulist.c
*  Function:   本文件中包含了对学生信息链表进行操作的参数。
*  Author：    ZhangLijun
*  UpdateDate: 2022-12-01
*  Copyright： ZhangLijun@NPU-CS 2022
*************************************************************/

#include <stdlib.h>
#include <string.h>
#include "stulist.h"

/*******************************************************
*  将学生信息插入到链表中。
*  参数：
*       studentList：保存所有学生信息的链表
*       stuNo：      待插入的学生学号
*       stuName：    待插入的学生姓名
*       stuScore：   待插入的学生成绩
*  返回值：插入学生之后的链表头指针
*******************************************************/
StudentInfoNode* insertNode(StudentInfoNode * studentList, long stuNo, char* stuName, float stuScore)
{
    StudentInfoNode *p1, *p2, *p;

    //构建新结点
    p=(StudentInfoNode *)malloc(sizeof(StudentInfoNode));
    p->no=stuNo;
    strcpy(p->name, stuName);
    p->score=stuScore;

    p1=studentList; //从头结点开始查找
    if(p1==NULL)
    {
        //链表为空，新结点成为首结点
        p->next = NULL;
        studentList = p;
    }
    else if(stuNo<p1->no)
    {
        //在头部插入
        p->next=studentList;
        studentList=p;
    }
    else
    {
        //查找合适的位置
        while(p1!=NULL && p1->no<stuNo)
        {
            p2=p1;
            p1=p1->next;
        }
        //在找到的位置插入新结点
        p->next=p2->next;
        p2->next=p;
    }

    return(studentList);
}

/*******************************************************
*  将指定学号的学生从链表中删除。
*  参数：
*       studentList：保存所有学生信息的链表
*       stuNo：      待删除的学生学号
*  返回值：插入学生之后的链表头指针
*******************************************************/
StudentInfoNode *deleteNode(StudentInfoNode *studentList, long stuNo)
{
    StudentInfoNode *p1, *p2;
    p1=studentList;
    if(p1!=NULL && p1->no==stuNo)
    {
        studentList=p1->next; //删除首结点
        free(p1);
    }
    else
    {
        while(p1!=NULL && p1->no!=stuNo)
        {
            p2=p1;
            p1=p1->next;
        }

        if(p1!=NULL)//找到了待删除结点
        {
            p2->next=p1->next;//将找到的结点删除
            free(p1);         //释放被删除结点的内存
        }

    }
    return(studentList); //返回头指针
}

/*******************************************************
*  在链表中查找指定学号的学生。
*  参数：
*       studentList：保存所有学生信息的链表
*       stuNo：      要查找的学生学号
*  返回值：
*       找到的学生所在结点指针，如果未找到，则返回NULL。
*******************************************************/
StudentInfoNode* searchNode(StudentInfoNode *studentList, long stuNo)
{
    StudentInfoNode *p;
    p=studentList;
    while(p!=NULL && p->no!=stuNo)
    {
        p=p->next;
    }
    return p;
}

/*******************************************************
功  能：销毁链表，将链表中每个节点所占用的内存释放。
参  数：
         studentList 待销毁的链表头指针
返回值：无
*******************************************************/
void destroyList(StudentInfoNode *studentList)
{
    StudentInfoNode *p, *p0;
    p=studentList;
    while(p!=NULL)
    {
        p0=p;
        p=p->next;
        free(p0);
    }
}
