#ifndef _STUDB_H
#define _STUDB_H

#define MAX_LENGTH_FILENAME 128

StudentInfoNode* loadStudentFromFile(FILE *fp, int fileType);
int readTextEntity(FILE *fp, long* pStuNo, char* pStuName, float* pStuScore);
int readBinaryEntity(FILE *fp, long* pStuNo, char* pStuName, float* pStuScore);
void saveStudentToFile(FILE *fp, int fileType, StudentInfoNode * studentList);

/*
StudentInfoNode *loadText();
void saveText(StudentInfoNode *head);
StudentInfoNode *loadBinary();
void saveBinary(StudentInfoNode *head);
*/

#endif
