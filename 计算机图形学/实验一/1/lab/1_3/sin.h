// sin.h : main header file for the SIN application
//

#if !defined(AFX_SIN_H__CD406E4D_EE56_4593_B99B_95DBE2F723FF__INCLUDED_)
#define AFX_SIN_H__CD406E4D_EE56_4593_B99B_95DBE2F723FF__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#ifndef __AFXWIN_H__
	#error include 'stdafx.h' before including this file for PCH
#endif

#include "resource.h"       // main symbols

/////////////////////////////////////////////////////////////////////////////
// CSinApp:
// See sin.cpp for the implementation of this class
//

class CSinApp : public CWinApp
{
public:
	CSinApp();

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSinApp)
	public:
	virtual BOOL InitInstance();
	//}}AFX_VIRTUAL

// Implementation
	//{{AFX_MSG(CSinApp)
	afx_msg void OnAppAbout();
		// NOTE - the ClassWizard will add and remove member functions here.
		//    DO NOT EDIT what you see in these blocks of generated code !
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};


/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_SIN_H__CD406E4D_EE56_4593_B99B_95DBE2F723FF__INCLUDED_)
