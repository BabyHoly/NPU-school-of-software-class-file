// task1.h : main header file for the TASK1 application
//

#if !defined(AFX_TASK1_H__64B216CB_894B_4548_928C_159672BB473C__INCLUDED_)
#define AFX_TASK1_H__64B216CB_894B_4548_928C_159672BB473C__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#ifndef __AFXWIN_H__
	#error include 'stdafx.h' before including this file for PCH
#endif

#include "resource.h"       // main symbols

/////////////////////////////////////////////////////////////////////////////
// CTask1App:
// See task1.cpp for the implementation of this class
//

class CTask1App : public CWinApp
{
public:
	CTask1App();

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CTask1App)
	public:
	virtual BOOL InitInstance();
	//}}AFX_VIRTUAL

// Implementation
	//{{AFX_MSG(CTask1App)
	afx_msg void OnAppAbout();
		// NOTE - the ClassWizard will add and remove member functions here.
		//    DO NOT EDIT what you see in these blocks of generated code !
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};


/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TASK1_H__64B216CB_894B_4548_928C_159672BB473C__INCLUDED_)
