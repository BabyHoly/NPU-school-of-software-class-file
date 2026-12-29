// task2.h : main header file for the TASK2 application
//

#if !defined(AFX_TASK2_H__76FF8DDA_98B3_4324_84F5_CB1D98771B0B__INCLUDED_)
#define AFX_TASK2_H__76FF8DDA_98B3_4324_84F5_CB1D98771B0B__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#ifndef __AFXWIN_H__
	#error include 'stdafx.h' before including this file for PCH
#endif

#include "resource.h"       // main symbols

/////////////////////////////////////////////////////////////////////////////
// CTask2App:
// See task2.cpp for the implementation of this class
//

class CTask2App : public CWinApp
{
public:
	CTask2App();

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CTask2App)
	public:
	virtual BOOL InitInstance();
	//}}AFX_VIRTUAL

// Implementation
	//{{AFX_MSG(CTask2App)
	afx_msg void OnAppAbout();
		// NOTE - the ClassWizard will add and remove member functions here.
		//    DO NOT EDIT what you see in these blocks of generated code !
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};


/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TASK2_H__76FF8DDA_98B3_4324_84F5_CB1D98771B0B__INCLUDED_)
