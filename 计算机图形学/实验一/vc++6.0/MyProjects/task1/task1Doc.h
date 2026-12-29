// task1Doc.h : interface of the CTask1Doc class
//
/////////////////////////////////////////////////////////////////////////////

#if !defined(AFX_TASK1DOC_H__64A31A3B_4A91_438C_8728_7670340D71CB__INCLUDED_)
#define AFX_TASK1DOC_H__64A31A3B_4A91_438C_8728_7670340D71CB__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000


class CTask1Doc : public CDocument
{
protected: // create from serialization only
	CTask1Doc();
	DECLARE_DYNCREATE(CTask1Doc)

// Attributes
public:

// Operations
public:

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CTask1Doc)
	public:
	virtual BOOL OnNewDocument();
	virtual void Serialize(CArchive& ar);
	//}}AFX_VIRTUAL

// Implementation
public:
	virtual ~CTask1Doc();
#ifdef _DEBUG
	virtual void AssertValid() const;
	virtual void Dump(CDumpContext& dc) const;
#endif

protected:

// Generated message map functions
protected:
	//{{AFX_MSG(CTask1Doc)
		// NOTE - the ClassWizard will add and remove member functions here.
		//    DO NOT EDIT what you see in these blocks of generated code !
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TASK1DOC_H__64A31A3B_4A91_438C_8728_7670340D71CB__INCLUDED_)
