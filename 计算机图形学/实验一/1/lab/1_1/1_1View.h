// 1_1View.h : interface of the CMy1_1View class
//
/////////////////////////////////////////////////////////////////////////////

#if !defined(AFX_1_1VIEW_H__66DDCC27_A461_49C2_92D4_E0BF2BD5FC8E__INCLUDED_)
#define AFX_1_1VIEW_H__66DDCC27_A461_49C2_92D4_E0BF2BD5FC8E__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000


class CMy1_1View : public CView
{
protected: // create from serialization only
	CMy1_1View();
	DECLARE_DYNCREATE(CMy1_1View)

// Attributes
public:
	CMy1_1Doc* GetDocument();

// Operations
public:

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CMy1_1View)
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
	virtual ~CMy1_1View();
#ifdef _DEBUG
	virtual void AssertValid() const;
	virtual void Dump(CDumpContext& dc) const;
#endif

protected:

// Generated message map functions
protected:
	//{{AFX_MSG(CMy1_1View)
		// NOTE - the ClassWizard will add and remove member functions here.
		//    DO NOT EDIT what you see in these blocks of generated code !
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

#ifndef _DEBUG  // debug version in 1_1View.cpp
inline CMy1_1Doc* CMy1_1View::GetDocument()
   { return (CMy1_1Doc*)m_pDocument; }
#endif

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_1_1VIEW_H__66DDCC27_A461_49C2_92D4_E0BF2BD5FC8E__INCLUDED_)
