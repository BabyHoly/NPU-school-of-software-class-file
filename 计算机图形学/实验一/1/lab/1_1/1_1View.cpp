// 1_1View.cpp : implementation of the CMy1_1View class
//

#include "stdafx.h"
#include "1_1.h"

#include "1_1Doc.h"
#include "1_1View.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CMy1_1View

IMPLEMENT_DYNCREATE(CMy1_1View, CView)

BEGIN_MESSAGE_MAP(CMy1_1View, CView)
	//{{AFX_MSG_MAP(CMy1_1View)
		// NOTE - the ClassWizard will add and remove mapping macros here.
		//    DO NOT EDIT what you see in these blocks of generated code!
	//}}AFX_MSG_MAP
	// Standard printing commands
	ON_COMMAND(ID_FILE_PRINT, CView::OnFilePrint)
	ON_COMMAND(ID_FILE_PRINT_DIRECT, CView::OnFilePrint)
	ON_COMMAND(ID_FILE_PRINT_PREVIEW, CView::OnFilePrintPreview)
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CMy1_1View construction/destruction

CMy1_1View::CMy1_1View()
{
	// TODO: add construction code here

}

CMy1_1View::~CMy1_1View()
{
}

BOOL CMy1_1View::PreCreateWindow(CREATESTRUCT& cs)
{
	// TODO: Modify the Window class or styles here by modifying
	//  the CREATESTRUCT cs

	return CView::PreCreateWindow(cs);
}

/////////////////////////////////////////////////////////////////////////////
// CMy1_1View drawing

void CMy1_1View::OnDraw(CDC* pDC)
{
	CMy1_1Doc* pDoc = GetDocument();
	ASSERT_VALID(pDoc);
	CBrush bodyBrush(RGB(150, 170, 190)); 
	CBrush headBrush(RGB(200, 200, 200)); 
	CBrush antennaBrush(RGB(100, 100, 100)); 
	CBrush armBrush(RGB(200, 150, 150)); 
	CBrush legBrush(RGB(150, 150, 200)); 
	CPen blackPen(PS_SOLID, 2, RGB(0, 0, 0)); 
	CBrush eyeBrush(RGB(255, 255, 255)); 
	CBrush mouthBrush(RGB(150, 150, 150)); 
	CBrush noseBrush(RGB(200, 150, 150)); 

	// 绘制身体
	pDC->SelectObject(&bodyBrush);
	pDC->SelectObject(&blackPen);
	pDC->RoundRect(100, 150, 200, 300, 20, 20); 

	// 绘制头部
	pDC->SelectObject(&headBrush);
	pDC->Rectangle(110, 100, 190, 150); 

	// 绘制天线
	pDC->SelectObject(&antennaBrush);
	pDC->MoveTo(130, 100);
	pDC->LineTo(130, 70);
	pDC->MoveTo(170, 100);
	pDC->LineTo(170, 70); 

	// 绘制眼睛
	pDC->SelectObject(&eyeBrush);
	pDC->Ellipse(130, 110, 150, 130); 
	pDC->Ellipse(150, 110, 170, 130); 

	// 绘制鼻子
	pDC->SelectObject(&noseBrush);
	pDC->Ellipse(145, 130, 155, 139); 

	// 绘制嘴巴
	pDC->SelectObject(&mouthBrush);
	pDC->MoveTo(130, 140);
	pDC->LineTo(170, 140); 

	
	// 左臂
	pDC->SelectObject(&armBrush);
	pDC->SelectObject(&blackPen);
	pDC->Rectangle(90, 200, 110, 250); 
	pDC->Ellipse(80, 230, 120, 250); 

	// 右臂
	pDC->Rectangle(190, 200, 210, 250); 
	pDC->Ellipse(180, 230, 220, 250); 

	// 左腿
	pDC->SelectObject(&legBrush);
	pDC->Rectangle(100, 300, 120, 350); 
	pDC->Ellipse(90, 330, 130, 350); 

	// 右腿
	pDC->Rectangle(180, 300, 200, 350); 
	pDC->Ellipse(170, 330, 210, 350); 

}

/////////////////////////////////////////////////////////////////////////////
// CMy1_1View printing

BOOL CMy1_1View::OnPreparePrinting(CPrintInfo* pInfo)
{
	// default preparation
	return DoPreparePrinting(pInfo);
}

void CMy1_1View::OnBeginPrinting(CDC* /*pDC*/, CPrintInfo* /*pInfo*/)
{
	// TODO: add extra initialization before printing
}

void CMy1_1View::OnEndPrinting(CDC* /*pDC*/, CPrintInfo* /*pInfo*/)
{
	// TODO: add cleanup after printing
}

/////////////////////////////////////////////////////////////////////////////
// CMy1_1View diagnostics

#ifdef _DEBUG
void CMy1_1View::AssertValid() const
{
	CView::AssertValid();
}

void CMy1_1View::Dump(CDumpContext& dc) const
{
	CView::Dump(dc);
}

CMy1_1Doc* CMy1_1View::GetDocument() // non-debug version is inline
{
	ASSERT(m_pDocument->IsKindOf(RUNTIME_CLASS(CMy1_1Doc)));
	return (CMy1_1Doc*)m_pDocument;
}
#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CMy1_1View message handlers
