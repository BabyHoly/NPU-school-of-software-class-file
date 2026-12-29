#ifndef MESSAGE_H_INCLUDED
#define MESSAGE_H_INCLUDED


#define MENU_ITEM_INSERT "增加学生"
#define MENU_ITEM_DELETE "删除学生"
#define MENU_ITEM_SEARCH "查找学生"
#define MENU_ITEM_LOAD "从文件中加载学生信息"
#define MENU_ITEM_SAVE "保存所有学生信息到文件"
#define MENU_ITEM_PRINT "查看所有学生信息"
#define MENU_ITEM_EXIT "退出"
#define MENU_PROMPT_SELECT "请输入要执行的功能序号"

#define SUBMENU_ITEM_TXT "文本文件"
#define SUBMENU_ITEM_BINARY "二进制文件"
#define SUBMENU_ITEM_BACK "返回上级菜单"
#define SUBMENU_PROMPT_SELECT "请输入要使用的文件类型或返回上级菜单"


#define INFO_STUNO_VALID "学号必须是4位数字，且不能以0开头。"
#define INFO_STUSCORE_VALID "成绩必须是百分制，在[0,100]区间内。"
#define INFO_FILEBINARY_VALID "二进制文件扩展名必须为.sib。"
#define INFO_FILETEXT_VALID "文本文件扩展名必须为.sit。"

#define ERR_STUNO_INVALID "无效的学号！"
#define ERR_STUNO_NOTFOUND "学号不存在！"
#define ERR_STUSCORE_INVALID "无效的成绩！"
#define ERR_FILENAME_INVALID "无效的文件名！"
#define ERR_FILENAME_NOEXIST "文件不存在！"
#define ERR_MENU_NOITEM "不存在该功能，请重新输入:"
#define ERR_SUBMENU_NOITEM "不存在该文件类型，请重新输入:"

#define PROMPT_INPUT_ALL "请输入学号、姓名和成绩，以空格分隔(返回主菜单请输入0 0 0):"
#define PROMPT_INPUT_STUNO "请输入学号(返回主菜单请输入0):"
#define PROMPT_INPUT_FILETEXT "请输入文件名，文本文件扩展名为.sit(返回请输入00):"
#define PROMPT_INPUT_FILEBINARY "请输入文件名，二进制文件扩展名为.sib(返回请输入00):"
#define PROMPT_INSERT_EXISTED "学号已存在！信息如下："
#define PROMPT_DELETE_STUINFO "要删除的学生信息:"
#define PROMPT_SEARCH_STUINFO "要查找的学生信息:"
#define PROMPT_RETURN_MAINMENU "\n请按任意键返回主菜单......"

#define MSG_SUCCESS_INSERT "添加学生信息成功！"
#define MSG_SUCCESS_DELETE "删除学生信息成功！"
#define MSG_NONE_DELETE "未删除！"

#define FORMAT_OUTPUT_STUINFO "学号：%ld\t 姓名：%s\t 成绩:%.2f\n"
#define FORMAT_PRINT_HEADER "序号\t学号\t姓名\t成绩\n"
#define FORMAT_PRINT_STUINFO "%d\t%ld\t%s\t%5.2f\n"
#define FORMAT_PRINT_TOTAL "共 %d 名学生.\n"
#define FORMAT_MENU_ITEM "%d. %s.\n"

#define CONFIRME_MSG_DELETE "确定要删除此学生信息吗？(Y/N)"

#endif // MESSAGE_H_INCLUDED
