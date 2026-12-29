// test1_2View.cpp : implementation of the CTest1_2View class
//

#include "stdafx.h"
#include "test1_2.h"

#include "test1_2Doc.h"
#include "test1_2View.h"
#include <Windows.h>


#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CTest1_2View

IMPLEMENT_DYNCREATE(CTest1_2View, CView)

BEGIN_MESSAGE_MAP(CTest1_2View, CView)
	//{{AFX_MSG_MAP(CTest1_2View)
		// NOTE - the ClassWizard will add and remove mapping macros here.
		//    DO NOT EDIT what you see in these blocks of generated code!
	//}}AFX_MSG_MAP
	// Standard printing commands
	ON_COMMAND(ID_FILE_PRINT, CView::OnFilePrint)
	ON_COMMAND(ID_FILE_PRINT_DIRECT, CView::OnFilePrint)
	ON_COMMAND(ID_FILE_PRINT_PREVIEW, CView::OnFilePrintPreview)
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CTest1_2View construction/destruction

CTest1_2View::CTest1_2View()
{
	// TODO: add construction code here

}

CTest1_2View::~CTest1_2View()
{
}

BOOL CTest1_2View::PreCreateWindow(CREATESTRUCT& cs)
{
	// TODO: Modify the Window class or styles here by modifying
	//  the CREATESTRUCT cs

	return CView::PreCreateWindow(cs);
}

/////////////////////////////////////////////////////////////////////////////
// CTest1_2View drawing

void CTest1_2View::OnDraw(CDC* pDC)
{
	CDC memDC;
	CBitmap bmp;
	CBitmap*pOldBmp=NULL;
	BITMAP bm;
	bmp.LoadBitmap(IDB_BITMAP1);
	bmp.GetBitmap(&bm);
	int Width=bm.bmWidth,Height=bm.bmHeight;
	memDC.CreateCompatibleDC(pDC);
	pOldBmp=memDC.SelectObject(&bmp);
	pDC->BitBlt(0,0,Width,Height,&memDC,0,0,SRCCOPY);
	memDC.SelectObject(pOldBmp);
	memDC.DeleteDC();
	bmp.DeleteObject();

}







/////////////////////////////////////////////////////////////////////////////
// CTest1_2View printing

BOOL CTest1_2View::OnPreparePrinting(CPrintInfo* pInfo)
{
	// default preparation
	return DoPreparePrinting(pInfo);
}

void CTest1_2View::OnBeginPrinting(CDC* /*pDC*/, CPrintInfo* /*pInfo*/)
{
	// TODO: add extra initialization before printing
}

void CTest1_2View::OnEndPrinting(CDC* /*pDC*/, CPrintInfo* /*pInfo*/)
{
	// TODO: add cleanup after printing
}

/////////////////////////////////////////////////////////////////////////////
// CTest1_2View diagnostics

#ifdef _DEBUG
void CTest1_2View::AssertValid() const
{
	CView::AssertValid();
}

void CTest1_2View::Dump(CDumpContext& dc) const
{
	CView::Dump(dc);
}

CTest1_2Doc* CTest1_2View::GetDocument() // non-debug version is inline
{
	ASSERT(m_pDocument->IsKindOf(RUNTIME_CLASS(CTest1_2Doc)));
	return (CTest1_2Doc*)m_pDocument;
}
#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CTest1_2View message handlers
