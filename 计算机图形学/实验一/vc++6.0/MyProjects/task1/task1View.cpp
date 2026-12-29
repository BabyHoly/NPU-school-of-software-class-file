// task1View.cpp : implementation of the CTask1View class
//

#include "stdafx.h"
#include "task1.h"

#include "task1Doc.h"
#include "task1View.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CTask1View

IMPLEMENT_DYNCREATE(CTask1View, CView)

BEGIN_MESSAGE_MAP(CTask1View, CView)
	//{{AFX_MSG_MAP(CTask1View)
		// NOTE - the ClassWizard will add and remove mapping macros here.
		//    DO NOT EDIT what you see in these blocks of generated code!
	//}}AFX_MSG_MAP
	// Standard printing commands
	ON_COMMAND(ID_FILE_PRINT, CView::OnFilePrint)
	ON_COMMAND(ID_FILE_PRINT_DIRECT, CView::OnFilePrint)
	ON_COMMAND(ID_FILE_PRINT_PREVIEW, CView::OnFilePrintPreview)
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CTask1View construction/destruction

CTask1View::CTask1View()
{
	// TODO: add construction code here

}

CTask1View::~CTask1View()
{
}

BOOL CTask1View::PreCreateWindow(CREATESTRUCT& cs)
{
	// TODO: Modify the Window class or styles here by modifying
	//  the CREATESTRUCT cs

	return CView::PreCreateWindow(cs);
}

/////////////////////////////////////////////////////////////////////////////
// CTask1View drawing

void CTask1View::OnDraw(CDC* pDC)
{
	CTask1Doc* pDoc = GetDocument();
	ASSERT_VALID(pDoc);
	// TODO: add draw code for native data here
	if (!pDoc)
        return;

    // 设置画笔和画刷
    CBrush bodyBrush(RGB(150, 200, 250)); // 身体颜色
    CBrush headBrush(RGB(255, 224, 189)); // 头部颜色
    CPen blackPen(PS_SOLID, 2, RGB(0, 0, 0)); // 黑色笔

    // 绘制身体
    pDC->SelectObject(&bodyBrush);
    pDC->SelectObject(&blackPen);
    pDC->Rectangle(100, 150, 200, 300); // 身体矩形

    // 绘制头部
    pDC->SelectObject(&headBrush);
    pDC->Ellipse(110, 70, 190, 150); // 头部椭圆

    // 绘制眼睛
    pDC->SelectObject(&blackPen);
    pDC->Ellipse(130, 90, 150, 110); // 左眼
    pDC->Ellipse(150, 90, 170, 110); // 右眼

    // 绘制鼻子
    pDC->MoveTo(145, 120);
    pDC->LineTo(155, 120); // 鼻子线

    // 绘制嘴
    pDC->Arc(130, 120, 170, 140, 130, 130, 170, 130); // 嘴巴弧线

    // 绘制四肢
    // 左臂
    pDC->MoveTo(100, 200);
    pDC->LineTo(70, 250); // 左臂线
    // 右臂
    pDC->MoveTo(200, 200);
    pDC->LineTo(230, 250); // 右臂线
    // 左腿
    pDC->MoveTo(120, 300);
    pDC->LineTo(100, 350); // 左腿线
    // 右腿
    pDC->MoveTo(180, 300);
    pDC->LineTo(200, 350); // 右腿线


}

/////////////////////////////////////////////////////////////////////////////
// CTask1View printing

BOOL CTask1View::OnPreparePrinting(CPrintInfo* pInfo)
{
	// default preparation
	return DoPreparePrinting(pInfo);
}

void CTask1View::OnBeginPrinting(CDC* /*pDC*/, CPrintInfo* /*pInfo*/)
{
	// TODO: add extra initialization before printing
}

void CTask1View::OnEndPrinting(CDC* /*pDC*/, CPrintInfo* /*pInfo*/)
{
	// TODO: add cleanup after printing
}

/////////////////////////////////////////////////////////////////////////////
// CTask1View diagnostics

#ifdef _DEBUG
void CTask1View::AssertValid() const
{
	CView::AssertValid();
}

void CTask1View::Dump(CDumpContext& dc) const
{
	CView::Dump(dc);
}

CTask1Doc* CTask1View::GetDocument() // non-debug version is inline
{
	ASSERT(m_pDocument->IsKindOf(RUNTIME_CLASS(CTask1Doc)));
	return (CTask1Doc*)m_pDocument;
}
#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CTask1View message handlers
