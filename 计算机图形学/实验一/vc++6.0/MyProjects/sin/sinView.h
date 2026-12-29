// sinView.h : interface of the CSinView class
//
/////////////////////////////////////////////////////////////////////////////

#if !defined(AFX_SINVIEW_H__8C923CB7_A141_4085_A677_11028DC568F3__INCLUDED_)
#define AFX_SINVIEW_H__8C923CB7_A141_4085_A677_11028DC568F3__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
#define MAX_BUBBLE 100
#include <afxwin.h>
class CSinView : public CView
{
protected: // create from serialization only
	CSinView();
	DECLARE_DYNCREATE(CSinView)

// Attributes
public:
	CSinDoc* GetDocument();

// Operations
public:

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSinView)
	public:
	virtual void OnDraw(CDC* pDC);  // overridden to draw this view
	virtual BOOL PreCreateWindow(CREATESTRUCT& cs);
	virtual void OnInitialUpdate();
	protected:
	virtual BOOL OnPreparePrinting(CPrintInfo* pInfo);
	virtual void OnBeginPrinting(CDC* pDC, CPrintInfo* pInfo);
	virtual void OnEndPrinting(CDC* pDC, CPrintInfo* pInfo);
	//}}AFX_VIRTUAL

// Implementation
public:
	bool showr[MAX_BUBBLE];
	bool showg[MAX_BUBBLE];
	CRect rectClient;
	CRect kuang;
	int gpaoCount;
	int rpaoCount;
	CRect gpao[MAX_BUBBLE];
	CRect rpao[MAX_BUBBLE];
	virtual ~CSinView();
#ifdef _DEBUG
	virtual void AssertValid() const;
	virtual void Dump(CDumpContext& dc) const;
#endif

protected:

// Generated message map functions
protected:
	//{{AFX_MSG(CSinView)
	afx_msg void OnLButtonDown(UINT nFlags, CPoint point);
	afx_msg void OnRButtonDown(UINT nFlags, CPoint point);
	afx_msg void OnTimer(UINT nIDEvent);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

#ifndef _DEBUG  // debug version in sinView.cpp
inline CSinDoc* CSinView::GetDocument()
   { return (CSinDoc*)m_pDocument; }
#endif

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_SINVIEW_H__8C923CB7_A141_4085_A677_11028DC568F3__INCLUDED_)
