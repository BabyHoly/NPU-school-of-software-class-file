#include <stdlib.h>
#include <stdio.h>
#include <string.h>
#include "stulist.h"
#include "studb.h"
#include "menu.h"


StudentInfoNode* loadStudentFromFile(FILE *fp, int fileType)
{
    StudentInfoNode *head=NULL, *p1, *p2;
    int ret,count=0;
    long stuNo;
    float stuScore;
    char stuName[MAX_LEN_STUNAME];
    while(!feof(fp))
    {
        if(fileType==Text)
        {
            ret=readTextEntity(fp, &stuNo, stuName, &stuScore);
        }
        else
        {
            ret=readBinaryEntity(fp, &stuNo, stuName, &stuScore);
        }

        if(ret <= 0)
        {
            break;
        }

        p1=(StudentInfoNode *)malloc(sizeof(StudentInfoNode));
        p1->no=stuNo;
        strcpy(p1->name, stuName);
        p1->score=stuScore;
        if(head==NULL)
        {
            head=p2=p1;
        }
        else
        {
            p2->next=p1;
            p2=p1;
        }
        count++;
    }
    p2->next=NULL;

    printf("成功加载 %d 名学生。\n", count);
    return head;
}



int readTextEntity(FILE *fp, long* pStuNo, char* pStuName, float* pStuScore)
{
    return fscanf(fp, "%ld\t%s\t%f", pStuNo, pStuName, pStuScore);
}

int readBinaryEntity(FILE *fp, long* pStuNo, char* pStuName, float* pStuScore)
{
    int ret,namelen;

    ret = fread(pStuNo, sizeof(*pStuNo), 1, fp);
    if(ret > 0)
    {
        fread(&namelen, sizeof(namelen), 1, fp);
        fread(pStuName, namelen, 1, fp);
        fread(pStuScore, sizeof(*pStuScore), 1, fp);
    }

    return ret;
}


void saveStudentToFile(FILE *fp, int fileType, StudentInfoNode * studentList)
{
    StudentInfoNode *p;
    int count=0,namelen;
    p=studentList;
    while(p!=NULL)
    {
        if(fileType==Text)
        {
            fprintf(fp, "%ld\t%s\t%5.2f\n", p->no, p->name, p->score);
        }
        else
        {
            fwrite(&(p->no), sizeof(long), 1, fp);
            namelen = strlen(p->name) + 1;
            fwrite(&namelen, sizeof(int), 1, fp);
            fwrite(p->name, namelen, 1, fp);
            fwrite(&(p->score), sizeof(float), 1, fp);
        }
        count++;
        p=p->next;
    }
    printf("成功保存 %d 名学生。\n", count);
}
