// task2View.h : interface of the CTask2View class
//
/////////////////////////////////////////////////////////////////////////////

#if !defined(AFX_TASK2VIEW_H__BBEB93B7_4413_4ABE_A416_8A08E78FEDAC__INCLUDED_)
#define AFX_TASK2VIEW_H__BBEB93B7_4413_4ABE_A416_8A08E78FEDAC__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000


class CTask2View : public CView
{
protected: // create from serialization only
	CTask2View();
	DECLARE_DYNCREATE(CTask2View)

// Attributes
public:
	CTask2Doc* GetDocument();

// Operations
public:

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CTask2View)
	public:
	virtual void OnDraw(CDC* pDC);  // overridden to draw this view
	virtual BOOL PreCreateWindow(CREATESTRUCT& cs);
	protected:
	virtual BOOL OnPreparePrinting(CPrintInfo* pInfo);
	virtual void OnBeginPrinting(CDC* pDC, CPrintInfo* pInfo);
	virtual void OnEndPrinting(CDC* pDC, CPrintInfo* pInfo);
	//}}AFX_VIRTUAL

// Implementation
public:
	virtual ~CTask2View();
#ifdef _DEBUG
	virtual void AssertValid() const;
	virtual void Dump(CDumpContext& dc) const;
#endif

protected:

// Generated message map functions
protected:
	//{{AFX_MSG(CTask2View)
		// NOTE - the ClassWizard will add and remove member functions here.
		//    DO NOT EDIT what you see in these blocks of generated code !
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

#ifndef _DEBUG  // debug version in task2View.cpp
inline CTask2Doc* CTask2View::GetDocument()
   { return (CTask2Doc*)m_pDocument; }
#endif

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TASK2VIEW_H__BBEB93B7_4413_4ABE_A416_8A08E78FEDAC__INCLUDED_)
