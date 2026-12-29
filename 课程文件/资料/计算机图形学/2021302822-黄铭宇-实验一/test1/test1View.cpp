// test1View.cpp : implementation of the CTest1View class
//

#include "stdafx.h"
#include "test1.h"

#include "test1Doc.h"
#include "test1View.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CTest1View

IMPLEMENT_DYNCREATE(CTest1View, CView)

BEGIN_MESSAGE_MAP(CTest1View, CView)
	//{{AFX_MSG_MAP(CTest1View)
		// NOTE - the ClassWizard will add and remove mapping macros here.
		//    DO NOT EDIT what you see in these blocks of generated code!
	//}}AFX_MSG_MAP
	// Standard printing commands
	ON_COMMAND(ID_FILE_PRINT, CView::OnFilePrint)
	ON_COMMAND(ID_FILE_PRINT_DIRECT, CView::OnFilePrint)
	ON_COMMAND(ID_FILE_PRINT_PREVIEW, CView::OnFilePrintPreview)
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CTest1View construction/destruction

CTest1View::CTest1View()
{
	// TODO: add construction code here

}

CTest1View::~CTest1View()
{
}

BOOL CTest1View::PreCreateWindow(CREATESTRUCT& cs)
{
	// TODO: Modify the Window class or styles here by modifying
	//  the CREATESTRUCT cs

	return CView::PreCreateWindow(cs);
}

/////////////////////////////////////////////////////////////////////////////
// CTest1View drawing

void CTest1View::OnDraw(CDC* pDC)
{
    CTest1Doc* pDoc = GetDocument();
    ASSERT_VALID(pDoc);

    // 获取视图的客户区矩形
    CRect clientRect;
    GetClientRect(&clientRect);

    int centerX = clientRect.Width() / 7;
    int centerY = clientRect.Height() / 2;

    // 创建GDI画刷对象，用于设置不同的填充颜色
    CBrush brushRed(RGB(255, 0, 0));
    CBrush brushGreen(RGB(0, 255, 0));
    CBrush brushBlue(RGB(0, 0, 255));

    // 创建GDI画笔对象，用于设置线的颜色和宽度
    CPen penBlack(PS_SOLID, 1, RGB(0, 0, 0));
    CPen penPurple(PS_SOLID, 2, RGB(128, 0, 128));

    // 绘制点
    pDC->SelectObject(&brushRed);
    pDC->SelectObject(&penBlack);
    pDC->SetPixel(centerX, centerY, RGB(255, 0, 0));

    // 绘制线
    pDC->MoveTo(centerX * 2, centerY);
    pDC->LineTo(centerX * 3, centerY);

    // 绘制矩形
    CRect rect(centerX * 4, centerY - 20, centerX * 5, centerY + 20);
    pDC->SelectObject(&brushGreen);
    pDC->SelectObject(&penBlack);
    pDC->Rectangle(&rect);

    // 绘制圆
    pDC->SelectObject(&brushBlue);
    pDC->Ellipse(centerX * 6 - 20, centerY - 20, centerX * 6 + 20, centerY + 20);

    // 绘制椭圆
    CRect ellipseRect(centerX * 6 - 40, centerY - 20, centerX * 6 + 40, centerY - 40);
    pDC->SelectObject(&brushRed);
    pDC->Ellipse(&ellipseRect);

    // 绘制多边形
    POINT polygonPoints[] = { {centerX * 4, centerY - 40}, {centerX * 4 - 15, centerY - 60}, {centerX * 5 + 15, centerY - 60} };
    pDC->SelectObject(&brushGreen);
    pDC->Polygon(polygonPoints, 3);

    // 绘制圆弧
    CRect arcRect(centerX * 2 - 20, centerY - 40, centerX * 3 + 20, centerY - 20);
    pDC->SelectObject(&penPurple);
    pDC->Arc(&arcRect, CPoint(centerX * 2, centerY - 40), CPoint(centerX * 3, centerY - 20));
}



/////////////////////////////////////////////////////////////////////////////
// CTest1View printing

BOOL CTest1View::OnPreparePrinting(CPrintInfo* pInfo)
{
	// default preparation
	return DoPreparePrinting(pInfo);
}

void CTest1View::OnBeginPrinting(CDC* /*pDC*/, CPrintInfo* /*pInfo*/)
{
	// TODO: add extra initialization before printing
}

void CTest1View::OnEndPrinting(CDC* /*pDC*/, CPrintInfo* /*pInfo*/)
{
	// TODO: add cleanup after printing
}

/////////////////////////////////////////////////////////////////////////////
// CTest1View diagnostics

#ifdef _DEBUG
void CTest1View::AssertValid() const
{
	CView::AssertValid();
}

void CTest1View::Dump(CDumpContext& dc) const
{
	CView::Dump(dc);
}

CTest1Doc* CTest1View::GetDocument() // non-debug version is inline
{
	ASSERT(m_pDocument->IsKindOf(RUNTIME_CLASS(CTest1Doc)));
	return (CTest1Doc*)m_pDocument;
}
#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CTest1View message handlers
