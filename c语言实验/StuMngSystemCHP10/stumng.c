/************************************************************
*  File：      stumng.c
*  Function:   本文件中包含了对学生信息的各种功能操作，由上层
*              的菜单函数调用，下层如果需要对链表操作，则调用链表
*              操作函数。
*  Author：    ZhangLijun
*  UpdateDate: 2022-12-01
*  Copyright： ZhangLijun@NPU-CS 2022
*************************************************************/

#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <memory.h>
#include "message.h"
#include "stulist.h"
#include "stumng.h"
#include "studb.h"
#include "menu.h"

/*******************************************************
*  判断学号是否有效。
*  参数：无
*       stuNo： 待判断的学号
*  返回值：
*       返回1表示改学号有效
*       返回0表示改学号无效
*******************************************************/
int isValidStuNo(long stuNo)
{
    //学号必须是4位数字，且不能以0开头
    if(stuNo>=1000 && stuNo<=9999)
    {
        return TRUE;
    }
    else
    {
        return FALSE;
    }
}

/*******************************************************
*  判断成绩是否有效的百分制成绩。
*  参数：无
*       score： 待判断的成绩
*  返回值：
*       返回1表示改成绩有效
*       返回0表示改成绩无效
*******************************************************/
int isValidScore(float score)
{
    //百分制成绩，必须在[0,100]区间范围内
    if(score>=0 && score<=100)
    {
        return TRUE;
    }
    else
    {
        return FALSE;
    }
}

/*******************************************************
*  判断文件名是否有效。
*  参数：无
*       fileName： 待判断的文件名
*       fileType： 文件的类型：文本文件或二进制文件
*  返回值：
*       返回TRUE表示文件名有效
*       返回FALSE表示文件名无效
*******************************************************/
int isValidFileName(char* fileName, int fileType)
{
    char* ext;

    if(fileType==Text)
    {
        ext=strstr(fileName, ".sit");
    }
    else
    {
        ext=strstr(fileName, ".sib");
    }


    if(ext!=NULL && strlen(ext)==4)
    {
        return TRUE;
    }
    else
    {
        return FALSE;
    }
}


/*******************************************************
*  输入学生学号，如果输入不正确，则重新输入，直到输入正确
*  为止。
*  参数：
*       pStuNo: 用于保存输入的学号。
*  返回值：
*       GOON:表示输入了一个有效的学号。
*       QUIT:表示输入了0，要退出当前的输入模式。
*******************************************************/
int inputValidStuNo(long* pStuNo)
{
    printf("\n%s", PROMPT_INPUT_STUNO);
    scanf("%ld", pStuNo);

    //如果学号不是0且输入的学号无效，则重复输入，直到输入有效的学号或者输入0为止
    while(*pStuNo!=0 && !isValidStuNo(*pStuNo))
    {
        printf("%s（%s）\n", ERR_STUNO_INVALID, INFO_STUNO_VALID);
        printf("\n%s", PROMPT_INPUT_STUNO);
        scanf("%ld", pStuNo);
    }

    if(*pStuNo!=0)
    {
        return GOON;
    }
    else
    {
        return QUIT;
    }
}

/*******************************************************
*  输入学生信息，如果输入不正确，则重新输入，直到输入正确
*  为止，或者输入0 0 0返回主菜单。
*  参数：
*       pStuNo：   保存输入的学生学号
*       pStuName： 保存输入的学生姓名
*       pStuScore：保存输入的学生成绩
*  返回值：
*       返回1：表示正确输入了学生信息
        返回0：表示不再输入，要返回主菜单
*******************************************************/
int inputValidStuInfo(long* pStuNo, char* pStuName, float* pStuScore)
{
    char errMsg[500], tempMsg[500];


    printf("\n%s\n", PROMPT_INPUT_ALL);
    scanf("%ld%s%f", pStuNo, pStuName, pStuScore);

    while(*pStuNo!=0 && (!isValidStuNo(*pStuNo) || !isValidScore(*pStuScore)))
    {
        memset(errMsg, 0, sizeof(errMsg));
        if(!isValidStuNo(*pStuNo))
        {
            sprintf(errMsg, "%s(%s)", ERR_STUNO_INVALID, INFO_STUNO_VALID);
        }
        if(!isValidScore(*pStuScore))
        {
            sprintf(tempMsg, "%s(%s)", ERR_STUSCORE_INVALID, INFO_STUSCORE_VALID);
            if(strlen(errMsg)>0)
            {
                strcat(errMsg, "\n");
            }
            strcat(errMsg, tempMsg);
        }
        printf("%s\n", errMsg);

        printf("\n%s\n", PROMPT_INPUT_ALL);
        scanf("%ld%s%f", pStuNo, pStuName, pStuScore);
    }

    if(*pStuNo!=0)
    {
        return GOON; //返回GOON表示正确输入了学生信息。
    }
    else
    {
        return QUIT;//返回QUIT表示退出当前的输入模式。
    }
}

/*******************************************************
*  输入文件名，如果输入不正确，则重新输入，直到输入正确
*  为止。
*  参数：
*       fileName: 用于保存输入的文件名。
*       fileType：文件类型
*  返回值：
*       GOON:表示输入了一个有效的文件名。
*       QUIT:表示输入了空字符串，要退出当前的输入模式。
*******************************************************/
int inputValidFileName(char* fileName, int fileType, int fileOper)
{
    FILE* fp;
    char* prompt, *valid;

    if(fileType==Text)
    {
        prompt=PROMPT_INPUT_FILETEXT;
        valid=INFO_FILETEXT_VALID;
    }
    else
    {
        prompt=PROMPT_INPUT_FILEBINARY;
        valid=INFO_FILEBINARY_VALID;
    }


    printf("\n%s", prompt);
    scanf("%s", fileName);

    while(strcmp(fileName, "00")!=0)
    {
        if(!isValidFileName(fileName, fileType))
        {
            printf("%s（%s）\n", ERR_FILENAME_INVALID, valid);
            printf("\n%s", prompt);
            scanf("%s", fileName);
        }
        else if(fileOper == Load)
        {
            fp=fopen(fileName, "rb");
            if(fp==NULL)
            {
                printf("%s\n", ERR_FILENAME_NOEXIST);
                printf("\n%s", prompt);
                scanf("%s", fileName);
            }
            else
            {
                fclose(fp);
                break;
            }
        }
        else
        {
            break;
        }
    }

    if(strcmp(fileName, "00")!=0)
    {
        return SUCCESS;
    }
    else
    {
        return FAIL;
    }
}

/*******************************************************
*  插入学生信息。
*  参数：
*       studentList：保存所有学生信息的链表

*  返回值：插入学生之后的链表头指针
*******************************************************/
StudentInfoNode * insertStudent(StudentInfoNode *studentList)
{
    long stuNo;
    char stuName[MAX_LEN_STUNAME];
    float stuScore;
    StudentInfoNode *p;
    int ret;

    //首先输入正确的学生信息
    ret=inputValidStuInfo(&stuNo, stuName, &stuScore);

    while(ret==GOON)//输入了正确的信息
    {
        p=searchNode(studentList, stuNo);//查找学号是否存在
        if(p!=NULL)//该学号已经存在
        {
            printf("%s\n", PROMPT_INSERT_EXISTED);
            printf(FORMAT_OUTPUT_STUINFO, p->no, p->name, p->score);
        }
        else//输入的学号不存在，则将其插入到链表中
        {
            studentList=insertNode(studentList, stuNo, stuName, stuScore);
            printf("%s\n",MSG_SUCCESS_INSERT);
        }

        ret=inputValidStuInfo(&stuNo, stuName, &stuScore);
    }
    return studentList;
}

/*******************************************************
*  删除学生信息。
*  参数：
*       studentList：保存所有学生信息的链表

*  返回值：删除学生之后的链表头指针
*******************************************************/
StudentInfoNode * deleteStudent(StudentInfoNode *studentList)
{
    StudentInfoNode *p;
    char choice;
    long stuNo;
    int ret;

    ret=inputValidStuNo(&stuNo);
    while(ret==GOON)
    {
        p=searchNode(studentList, stuNo);
        if(p==NULL)
        {
            printf("%s\n", ERR_STUNO_NOTFOUND);
        }
        else
        {
            printf("%s\n", PROMPT_DELETE_STUINFO);
            printf(FORMAT_OUTPUT_STUINFO, p->no, p->name, p->score);
            printf("%s", CONFIRME_MSG_DELETE);
            fflush(stdin);
            scanf("%c",&choice);
            if(choice =='Y' || choice == 'y')
            {
                studentList=deleteNode(studentList, stuNo);
                printf("%s\n", MSG_SUCCESS_DELETE);
            }
            else
            {
                printf("%s\n", MSG_NONE_DELETE);
            }
        }
        ret=inputValidStuNo(&stuNo);
    }

    return(studentList);//返回头指针
}

/*******************************************************
*  插入学生信息。
*  参数：
*       studentList：保存所有学生信息的链表
*  返回值：无
*******************************************************/
void searchStudent(StudentInfoNode *studentList)
{
    StudentInfoNode *p;
    long stuNo;
    int ret;

    ret=inputValidStuNo(&stuNo);
    while(ret==GOON)
    {
        p=searchNode(studentList, stuNo);
        if(p==NULL)
        {
            printf("%s\n", ERR_STUNO_NOTFOUND);
        }
        else
        {
            printf("%s\n", PROMPT_SEARCH_STUINFO);
            printf(FORMAT_OUTPUT_STUINFO, p->no, p->name, p->score);
        }
        ret=inputValidStuNo(&stuNo);
    }
}

/*******************************************************
*  打印输出所有学生信息。
*  参数：
*       studentList：保存所有学生信息的链表

*  返回值：无
*******************************************************/
void printStudentList(StudentInfoNode * studentList)
{
    struct student *p;
    int count=0;
    p=studentList;
    printf(FORMAT_PRINT_HEADER);//输出表头
    while(p!=NULL)//遍历输出所有学生信息
    {
        count++;
        printf(FORMAT_PRINT_STUINFO, count, p->no, p->name, p->score);
        p=p->next;
    }
    printf(FORMAT_PRINT_TOTAL, count);//输出学生总数
}

/*******************************************************
*  从文件中加载所有学生信息，加载后需要把当前的列表销毁
*  参数：
*       studentList：当前保存所有学生信息的链表
*       fileType:    要加载的文件类型，可以是Text或Binary
*  返回值：
*       返回新构建的学生信息列表。
*******************************************************/
StudentInfoNode* loadStudent(StudentInfoNode * studentList, int fileType)
{
    char fileName[MAX_LENGTH_FILENAME];
    FILE *fp;
    StudentInfoNode * head=studentList;
    int ret;

    ret=inputValidFileName(fileName, fileType, Load);

    //没有文件，无需读取
    if(ret==SUCCESS)
    {
        fp=fopen(fileName, fileType==Text ? "r" : "rb");
        head=loadStudentFromFile(fp, fileType);
        destroyList(studentList);//构建了新的链表，需要把原来的销毁。
        fclose(fp);
    }

    return head;
}

/*******************************************************
*  将所有学生信息保存到文件中。
*  参数：
*       studentList：当前保存所有学生信息的链表
*       fileType:    要保存的文件类型，可以是Text或Binary
*  返回值：无
*******************************************************/
void saveStudent(StudentInfoNode * studentList, int fileType)
{
    char fileName[MAX_LENGTH_FILENAME];
    FILE *fp;
    int ret;

    ret=inputValidFileName(fileName, fileType, Save);

    if(ret==SUCCESS)
    {
        fp=fopen(fileName, fileType==Text ? "w" : "wb");
        saveStudentToFile(fp, fileType, studentList);
        fclose(fp);
    }
}



