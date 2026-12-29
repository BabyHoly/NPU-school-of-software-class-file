// task2Doc.h : interface of the CTask2Doc class
//
/////////////////////////////////////////////////////////////////////////////

#if !defined(AFX_TASK2DOC_H__3CE9D0D7_004E_4D8C_B530_DA771CDD799E__INCLUDED_)
#define AFX_TASK2DOC_H__3CE9D0D7_004E_4D8C_B530_DA771CDD799E__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000


class CTask2Doc : public CDocument
{
protected: // create from serialization only
	CTask2Doc();
	DECLARE_DYNCREATE(CTask2Doc)

// Attributes
public:

// Operations
public:

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CTask2Doc)
	public:
	virtual BOOL OnNewDocument();
	virtual void Serialize(CArchive& ar);
	//}}AFX_VIRTUAL

// Implementation
public:
	virtual ~CTask2Doc();
#ifdef _DEBUG
	virtual void AssertValid() const;
	virtual void Dump(CDumpContext& dc) const;
#endif

protected:

// Generated message map functions
protected:
	//{{AFX_MSG(CTask2Doc)
		// NOTE - the ClassWizard will add and remove member functions here.
		//    DO NOT EDIT what you see in these blocks of generated code !
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TASK2DOC_H__3CE9D0D7_004E_4D8C_B530_DA771CDD799E__INCLUDED_)
