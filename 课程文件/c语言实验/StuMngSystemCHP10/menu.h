#ifndef MENU_H_INCLUDED
#define MENU_H_INCLUDED

#include "stulist.h"

typedef enum {Insert=1, Delete, Search, Print, Load, Save, Exit} EnumMainMenuItem;
typedef enum {Text=1, Binary, Back} EnumSubMenuItem;

void processMenu(StudentInfoNode * studentList);
int selectMenu();
int selectFileTypeSubMenu();

#endif // MENU_H_INCLUDED
