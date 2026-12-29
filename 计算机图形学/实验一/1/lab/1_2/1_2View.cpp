// 1_2View.cpp : implementation of the CMy1_2View class
//

#include "stdafx.h"
#include "1_2.h"

#include "1_2Doc.h"
#include "1_2View.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CMy1_2View

IMPLEMENT_DYNCREATE(CMy1_2View, CView)

BEGIN_MESSAGE_MAP(CMy1_2View, CView)
	//{{AFX_MSG_MAP(CMy1_2View)
		// NOTE - the ClassWizard will add and remove mapping macros here.
		//    DO NOT EDIT what you see in these blocks of generated code!
	//}}AFX_MSG_MAP
	// Standard printing commands
	ON_COMMAND(ID_FILE_PRINT, CView::OnFilePrint)
	ON_COMMAND(ID_FILE_PRINT_DIRECT, CView::OnFilePrint)
	ON_COMMAND(ID_FILE_PRINT_PREVIEW, CView::OnFilePrintPreview)
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CMy1_2View construction/destruction

CMy1_2View::CMy1_2View()
{
	// TODO: add construction code here

}

CMy1_2View::~CMy1_2View()
{
}

BOOL CMy1_2View::PreCreateWindow(CREATESTRUCT& cs)
{
	// TODO: Modify the Window class or styles here by modifying
	//  the CREATESTRUCT cs

	return CView::PreCreateWindow(cs);
}

/////////////////////////////////////////////////////////////////////////////
// CMy1_2View drawing

void CMy1_2View::OnDraw(CDC* pDC)
{
	CMy1_2Doc* pDoc = GetDocument();
	ASSERT_VALID(pDoc);
	if (!pDoc)
        return;

    CDC memDC;
    CBitmap bmp;
    CBitmap* pOldBmp = NULL;
    BITMAP bm;
    
    bmp.LoadBitmap(IDB_BITMAP1); 
    bmp.GetBitmap(&bm);

    memDC.CreateCompatibleDC(pDC);
    pOldBmp = memDC.SelectObject(&bmp);
    
    int Width = bm.bmWidth;
    int Height = bm.bmHeight;
    int frameThickness = 15; 
    int shadowOffset = 5;    
    int left = 50;           
    int top = 50;            

    // 绘制相框阴影
    CBrush shadowBrush(RGB(105, 105, 105)); 
    pDC->SelectObject(&shadowBrush);
    pDC->Rectangle(left - frameThickness + shadowOffset, top - frameThickness + shadowOffset, left + Width + frameThickness + shadowOffset, top + Height + frameThickness + shadowOffset);

    // 绘制相框
    CBrush frameBrush(RGB(100, 100, 100)); 
    pDC->SelectObject(&frameBrush);
    pDC->Rectangle(left - frameThickness, top - frameThickness, left + Width + frameThickness, top + Height + frameThickness);

    // 绘制油画
    pDC->BitBlt(left, top, Width, Height, &memDC, 0, 0, SRCCOPY);

    
    memDC.SelectObject(pOldBmp);
    memDC.DeleteDC();
    bmp.DeleteObject();
}

/////////////////////////////////////////////////////////////////////////////
// CMy1_2View printing

BOOL CMy1_2View::OnPreparePrinting(CPrintInfo* pInfo)
{
	// default preparation
	return DoPreparePrinting(pInfo);
}

void CMy1_2View::OnBeginPrinting(CDC* /*pDC*/, CPrintInfo* /*pInfo*/)
{
	// TODO: add extra initialization before printing
}

void CMy1_2View::OnEndPrinting(CDC* /*pDC*/, CPrintInfo* /*pInfo*/)
{
	// TODO: add cleanup after printing
}

/////////////////////////////////////////////////////////////////////////////
// CMy1_2View diagnostics

#ifdef _DEBUG
void CMy1_2View::AssertValid() const
{
	CView::AssertValid();
}

void CMy1_2View::Dump(CDumpContext& dc) const
{
	CView::Dump(dc);
}

CMy1_2Doc* CMy1_2View::GetDocument() // non-debug version is inline
{
	ASSERT(m_pDocument->IsKindOf(RUNTIME_CLASS(CMy1_2Doc)));
	return (CMy1_2Doc*)m_pDocument;
}
#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CMy1_2View message handlers
