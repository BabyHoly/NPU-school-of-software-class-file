// 1_2.h : main header file for the 1_2 application
//

#if !defined(AFX_1_2_H__3D9655EF_139C_4FA2_B8C5_5644ED3805D9__INCLUDED_)
#define AFX_1_2_H__3D9655EF_139C_4FA2_B8C5_5644ED3805D9__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#ifndef __AFXWIN_H__
	#error include 'stdafx.h' before including this file for PCH
#endif

#include "resource.h"       // main symbols

/////////////////////////////////////////////////////////////////////////////
// CMy1_2App:
// See 1_2.cpp for the implementation of this class
//

class CMy1_2App : public CWinApp
{
public:
	CMy1_2App();

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CMy1_2App)
	public:
	virtual BOOL InitInstance();
	//}}AFX_VIRTUAL

// Implementation
	//{{AFX_MSG(CMy1_2App)
	afx_msg void OnAppAbout();
		// NOTE - the ClassWizard will add and remove member functions here.
		//    DO NOT EDIT what you see in these blocks of generated code !
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};


/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_1_2_H__3D9655EF_139C_4FA2_B8C5_5644ED3805D9__INCLUDED_)
