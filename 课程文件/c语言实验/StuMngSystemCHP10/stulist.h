#ifndef STULIST_H_INCLUDED
#define STULIST_H_INCLUDED

#define MAX_LEN_STUNAME 20
#define SUCCESS 1
#define FAIL 0

typedef struct student
{
    long no;
    char name[MAX_LEN_STUNAME];
    float score;
    struct student  *next;
} StudentInfoNode;

StudentInfoNode* insertNode(StudentInfoNode *studentList, long stuNo, char* stuName, float stuScore);
StudentInfoNode *deleteNode(StudentInfoNode *studentList, long num);
StudentInfoNode* searchNode(StudentInfoNode *studentList, long num);
void destroyList(StudentInfoNode *studentList);

#endif // STULIST_H_INCLUDED
