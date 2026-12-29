// 1_1Doc.h : interface of the CMy1_1Doc class
//
/////////////////////////////////////////////////////////////////////////////

#if !defined(AFX_1_1DOC_H__E8857F6A_49D6_4DA0_97F4_8CB9989BB3A8__INCLUDED_)
#define AFX_1_1DOC_H__E8857F6A_49D6_4DA0_97F4_8CB9989BB3A8__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000


class CMy1_1Doc : public CDocument
{
protected: // create from serialization only
	CMy1_1Doc();
	DECLARE_DYNCREATE(CMy1_1Doc)

// Attributes
public:

// Operations
public:

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CMy1_1Doc)
	public:
	virtual BOOL OnNewDocument();
	virtual void Serialize(CArchive& ar);
	//}}AFX_VIRTUAL

// Implementation
public:
	virtual ~CMy1_1Doc();
#ifdef _DEBUG
	virtual void AssertValid() const;
	virtual void Dump(CDumpContext& dc) const;
#endif

protected:

// Generated message map functions
protected:
	//{{AFX_MSG(CMy1_1Doc)
		// NOTE - the ClassWizard will add and remove member functions here.
		//    DO NOT EDIT what you see in these blocks of generated code !
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_1_1DOC_H__E8857F6A_49D6_4DA0_97F4_8CB9989BB3A8__INCLUDED_)
