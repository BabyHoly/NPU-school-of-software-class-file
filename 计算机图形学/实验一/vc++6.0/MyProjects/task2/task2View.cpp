// task2View.cpp : implementation of the CTask2View class
//

#include "stdafx.h"
#include "task2.h"

#include "task2Doc.h"
#include "task2View.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CTask2View

IMPLEMENT_DYNCREATE(CTask2View, CView)

BEGIN_MESSAGE_MAP(CTask2View, CView)
	//{{AFX_MSG_MAP(CTask2View)
		// NOTE - the ClassWizard will add and remove mapping macros here.
		//    DO NOT EDIT what you see in these blocks of generated code!
	//}}AFX_MSG_MAP
	// Standard printing commands
	ON_COMMAND(ID_FILE_PRINT, CView::OnFilePrint)
	ON_COMMAND(ID_FILE_PRINT_DIRECT, CView::OnFilePrint)
	ON_COMMAND(ID_FILE_PRINT_PREVIEW, CView::OnFilePrintPreview)
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CTask2View construction/destruction

CTask2View::CTask2View()
{
	// TODO: add construction code here

}

CTask2View::~CTask2View()
{
}

BOOL CTask2View::PreCreateWindow(CREATESTRUCT& cs)
{
	// TODO: Modify the Window class or styles here by modifying
	//  the CREATESTRUCT cs

	return CView::PreCreateWindow(cs);
}

/////////////////////////////////////////////////////////////////////////////
// CTask2View drawing

void CTask2View::OnDraw(CDC* pDC)
{
	CTask2Doc* pDoc = GetDocument();
	ASSERT_VALID(pDoc);
	// TODO: add draw code for native data here
	if (!pDoc)
       return;

    // 创建内存设备上下文
    CDC memDC;
    CBitmap bmp;
    CBitmap* pOldBmp = NULL;
    BITMAP bm;

    // 加载位图资源
    bmp.LoadBitmap(IDB_BITMAP1); 
    bmp.GetBitmap(&bm);

    memDC.CreateCompatibleDC(pDC);
    pOldBmp = memDC.SelectObject(&bmp);

    // 绘制相框
    int Width = bm.bmWidth;
    int Height = bm.bmHeight;
    int frameThickness = 10; // 相框厚度
    int left = 50; // 相框左上角 X 坐标
    int top = 50;  // 相框左上角 Y 坐标

    CBrush frameBrush(RGB(139, 69, 19)); // 相框颜色
    pDC->SelectObject(&frameBrush);
    pDC->Rectangle(left - frameThickness, top - frameThickness,
                   left + Width + frameThickness, top + Height + frameThickness);

    // 绘制油画
    pDC->BitBlt(left, top, Width, Height, &memDC, 0, 0, SRCCOPY);

    // 清理
    memDC.SelectObject(pOldBmp);
    memDC.DeleteDC();
    bmp.DeleteObject();
}

/////////////////////////////////////////////////////////////////////////////
// CTask2View printing

BOOL CTask2View::OnPreparePrinting(CPrintInfo* pInfo)
{
	// default preparation
	return DoPreparePrinting(pInfo);
}

void CTask2View::OnBeginPrinting(CDC* /*pDC*/, CPrintInfo* /*pInfo*/)
{
	// TODO: add extra initialization before printing
}

void CTask2View::OnEndPrinting(CDC* /*pDC*/, CPrintInfo* /*pInfo*/)
{
	// TODO: add cleanup after printing
}

/////////////////////////////////////////////////////////////////////////////
// CTask2View diagnostics

#ifdef _DEBUG
void CTask2View::AssertValid() const
{
	CView::AssertValid();
}

void CTask2View::Dump(CDumpContext& dc) const
{
	CView::Dump(dc);
}

CTask2Doc* CTask2View::GetDocument() // non-debug version is inline
{
	ASSERT(m_pDocument->IsKindOf(RUNTIME_CLASS(CTask2Doc)));
	return (CTask2Doc*)m_pDocument;
}
#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CTask2View message handlers
