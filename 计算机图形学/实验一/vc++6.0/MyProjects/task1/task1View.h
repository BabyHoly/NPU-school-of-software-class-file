// task1View.h : interface of the CTask1View class
//
/////////////////////////////////////////////////////////////////////////////

#if !defined(AFX_TASK1VIEW_H__BAA0E7C3_68D6_4EB4_8416_EB5472E782BA__INCLUDED_)
#define AFX_TASK1VIEW_H__BAA0E7C3_68D6_4EB4_8416_EB5472E782BA__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000


class CTask1View : public CView
{
protected: // create from serialization only
	CTask1View();
	DECLARE_DYNCREATE(CTask1View)

// Attributes
public:
	CTask1Doc* GetDocument();

// Operations
public:

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CTask1View)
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
	virtual ~CTask1View();
#ifdef _DEBUG
	virtual void AssertValid() const;
	virtual void Dump(CDumpContext& dc) const;
#endif

protected:

// Generated message map functions
protected:
	//{{AFX_MSG(CTask1View)
		// NOTE - the ClassWizard will add and remove member functions here.
		//    DO NOT EDIT what you see in these blocks of generated code !
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

#ifndef _DEBUG  // debug version in task1View.cpp
inline CTask1Doc* CTask1View::GetDocument()
   { return (CTask1Doc*)m_pDocument; }
#endif

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TASK1VIEW_H__BAA0E7C3_68D6_4EB4_8416_EB5472E782BA__INCLUDED_)
