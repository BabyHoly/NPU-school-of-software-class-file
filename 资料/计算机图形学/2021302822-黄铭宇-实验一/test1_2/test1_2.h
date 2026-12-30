// test1_2.h : main header file for the TEST1_2 application
//

#if !defined(AFX_TEST1_2_H__1CB1D9E8_EF3E_40DA_AF43_89EB14A1DA1C__INCLUDED_)
#define AFX_TEST1_2_H__1CB1D9E8_EF3E_40DA_AF43_89EB14A1DA1C__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#ifndef __AFXWIN_H__
	#error include 'stdafx.h' before including this file for PCH
#endif

#include "resource.h"       // main symbols

/////////////////////////////////////////////////////////////////////////////
// CTest1_2App:
// See test1_2.cpp for the implementation of this class
//

class CTest1_2App : public CWinApp
{
public:
	CTest1_2App();

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CTest1_2App)
	public:
	virtual BOOL InitInstance();
	//}}AFX_VIRTUAL

// Implementation
	//{{AFX_MSG(CTest1_2App)
	afx_msg void OnAppAbout();
		// NOTE - the ClassWizard will add and remove member functions here.
		//    DO NOT EDIT what you see in these blocks of generated code !
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};


/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TEST1_2_H__1CB1D9E8_EF3E_40DA_AF43_89EB14A1DA1C__INCLUDED_)
