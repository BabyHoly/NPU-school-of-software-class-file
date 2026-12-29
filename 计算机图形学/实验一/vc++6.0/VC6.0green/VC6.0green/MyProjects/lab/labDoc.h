// labDoc.h : interface of the CLabDoc class
//
/////////////////////////////////////////////////////////////////////////////

#if !defined(AFX_LABDOC_H__508533A2_FD50_4276_AB8B_60480D8DBDB9__INCLUDED_)
#define AFX_LABDOC_H__508533A2_FD50_4276_AB8B_60480D8DBDB9__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000


class CLabDoc : public CDocument
{
protected: // create from serialization only
	CLabDoc();
	DECLARE_DYNCREATE(CLabDoc)

// Attributes
public:

// Operations
public:

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLabDoc)
	public:
	virtual BOOL OnNewDocument();
	virtual void Serialize(CArchive& ar);
	//}}AFX_VIRTUAL

// Implementation
public:
	virtual ~CLabDoc();
#ifdef _DEBUG
	virtual void AssertValid() const;
	virtual void Dump(CDumpContext& dc) const;
#endif

protected:

// Generated message map functions
protected:
	//{{AFX_MSG(CLabDoc)
		// NOTE - the ClassWizard will add and remove member functions here.
		//    DO NOT EDIT what you see in these blocks of generated code !
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_LABDOC_H__508533A2_FD50_4276_AB8B_60480D8DBDB9__INCLUDED_)
