#ifndef STUMNG_H_INCLUDED
#define STUMNG_H_INCLUDED

#define TRUE 1
#define FALSE 0

#define GOON 1
#define QUIT 0

StudentInfoNode * insertStudent(StudentInfoNode *studentList);
StudentInfoNode * deleteStudent(StudentInfoNode *studentList);
void searchStudent(StudentInfoNode *studentList);
void printStudentList(StudentInfoNode * studentList);
StudentInfoNode* loadStudent(StudentInfoNode * studentList, int fileType);
void saveStudent(StudentInfoNode * studentList, int fileType);

#endif // STUMNG_H_INCLUDED
