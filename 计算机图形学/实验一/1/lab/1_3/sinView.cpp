// sinView.cpp : implementation of the CSinView class
//

#include "stdafx.h"
#include "sin.h"

#include "sinDoc.h"
#include "sinView.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CSinView

IMPLEMENT_DYNCREATE(CSinView, CView)

BEGIN_MESSAGE_MAP(CSinView, CView)
	//{{AFX_MSG_MAP(CSinView)
	ON_WM_LBUTTONDOWN()
	ON_WM_RBUTTONDOWN()
	ON_WM_TIMER()
	//}}AFX_MSG_MAP
	// Standard printing commands
	ON_COMMAND(ID_FILE_PRINT, CView::OnFilePrint)
	ON_COMMAND(ID_FILE_PRINT_DIRECT, CView::OnFilePrint)
	ON_COMMAND(ID_FILE_PRINT_PREVIEW, CView::OnFilePrintPreview)
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CSinView construction/destruction

CSinView::CSinView()
{
	// TODO: add construction code here

}

CSinView::~CSinView()
{
}

BOOL CSinView::PreCreateWindow(CREATESTRUCT& cs)
{
	// TODO: Modify the Window class or styles here by modifying
	//  the CREATESTRUCT cs

	return CView::PreCreateWindow(cs);
}

/////////////////////////////////////////////////////////////////////////////
// CSinView drawing

void CSinView::OnDraw(CDC* pDC)
{
	CSinDoc* pDoc = GetDocument();
	ASSERT_VALID(pDoc);

	// 使用虚线绘制矩形边框
	CPen penNew, *ppenOld;
	penNew.CreatePen(PS_DASH, 2, RGB(255, 0, 255)); // 使用虚线样式
	ppenOld = pDC->SelectObject(&penNew);
	pDC->Rectangle(rectangle); // 绘制虚线矩形
	pDC->SelectObject(ppenOld);

	// 创建用于紫色泡泡的画刷
	CBrush brushPurple, *pbrushOld;
	brushPurple.CreateSolidBrush(RGB(128, 0, 128)); // 紫色
	pbrushOld = pDC->SelectObject(&brushPurple);

	for (int i = 0; i <= Count2; i++) {
		if (show1[i] == true) {
			pDC->Ellipse(p2[i]); // 绘制紫色填充的泡泡
		}
	}
	pDC->SelectObject(pbrushOld);

	// 创建用于橙色泡泡的画刷
	CBrush brushOrange, *pbrushOld1;
	brushOrange.CreateSolidBrush(RGB(255, 165, 0)); // 橙色
	pbrushOld1 = pDC->SelectObject(&brushOrange);

	for (int j = 0; j <= Count1; j++) {
		if (show2[j] == true) {
			pDC->Ellipse(p1[j]); // 绘制橙色填充的泡泡
		}
	}
	pDC->SelectObject(pbrushOld1);

	// 显示泡泡数量提示信息
	CString s;
	s.Format("紫色泡泡数量: %d", Count2);
	pDC->TextOut(rectClient.left / 8 * 7 + 100, rectClient.top / 5, s);

	CString s1;
	s1.Format("橙色泡泡数量: %d", Count1);
	pDC->TextOut(rectClient.left / 8 * 7 + 100, rectClient.top / 4 + 20, s1);

	// 显示点击提示信息
	CString s2;
	s2.Format("左键产生紫色泡泡, 右键产生橙色泡泡");
	pDC->TextOut(rectClient.left / 8 * 7 + 100, rectClient.top / 4 + 60, s2);
}

/////////////////////////////////////////////////////////////////////////////
// CSinView printing

BOOL CSinView::OnPreparePrinting(CPrintInfo* pInfo)
{
	// default preparation
	return DoPreparePrinting(pInfo);
}

void CSinView::OnBeginPrinting(CDC* /*pDC*/, CPrintInfo* /*pInfo*/)
{
	// TODO: add extra initialization before printing
}

void CSinView::OnEndPrinting(CDC* /*pDC*/, CPrintInfo* /*pInfo*/)
{
	// TODO: add cleanup after printing
}

/////////////////////////////////////////////////////////////////////////////
// CSinView diagnostics

#ifdef _DEBUG
void CSinView::AssertValid() const
{
	CView::AssertValid();
}

void CSinView::Dump(CDumpContext& dc) const
{
	CView::Dump(dc);
}

CSinDoc* CSinView::GetDocument() // non-debug version is inline
{
	ASSERT(m_pDocument->IsKindOf(RUNTIME_CLASS(CSinDoc)));
	return (CSinDoc*)m_pDocument;
}
#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CSinView message handlers

void CSinView::OnLButtonDown(UINT nFlags, CPoint point) 
{
	// TODO: Add your message handler code here and/or call default
	
	CView::OnLButtonDown(nFlags, point);
	if(rectangle.PtInRect(point))
	{
		int r=rand()%10+10;
		if(Count2<MAX_BUBBLE)
		{
			show1[Count2]=true;
			CRect rect(point.x-r,point.y-r,point.x+r,point.y+r);		
			p2[Count2]=rect;
			Count2++;
			CRect text(rectClient.left/8*7,rectClient.top,
						rectClient.left/8*7+500,rectClient.top+50);
			InvalidateRect(text,TRUE);
		}
		InvalidateRect(p2[Count2],TRUE);
	}
}	
			

void CSinView::OnRButtonDown(UINT nFlags, CPoint point) 
{
	// TODO: Add your message handler code here and/or call default
	
	CView::OnRButtonDown(nFlags, point);
	if(rectangle.PtInRect(point))
	{
		int r=rand()%10+10;
		if(Count1<MAX_BUBBLE)
		{
			show2[Count1]=true;
			
			p1[Count1]=CRect(point.x-r,point.y-r,point.x+r,point.y+r);
			Count1++;
			CRect text(rectClient.left/8*7+50,rectClient.top,
						rectClient.left/8*7+500,rectClient.top+100);
			InvalidateRect(text,TRUE);
		}
		InvalidateRect(p1[Count1],TRUE);
	}
}

void CSinView::OnTimer(UINT nIDEvent) 
{
	// TODO: Add your message handler code here and/or call default
	CView::OnTimer(nIDEvent);
	for(int i=0;i<Count2;i++)
	{
		if(show1[i]=true)
		{
			InvalidateRect(p2[i],FALSE);
			p2[i].top+=5;
			p2[i].bottom+=7;
			p2[i].left-=1;
			p2[i].right+=1;
			InvalidateRect(p2[i],FALSE);
		}
		if(p2[i].bottom>rectangle.bottom||p2[i].left<rectangle.left||
			p2[i].right>rectangle.right||p2[i].top<rectangle.top)
		{
			show1[i]=false;
		}	
	}

/////////////////////////////////////////////////////////////////
	for(int j=0;j<Count1;j++)
	{
		if(show2[j]==true)
		{
			InvalidateRect(p1[j],FALSE);
			p1[j].top-=7;
			p1[j].bottom-=5;
			p1[j].left-=1;
			p1[j].right+=1;
			InvalidateRect(p1[j],FALSE);
		}
		if(p1[j].bottom>rectangle.bottom||p1[j].left<rectangle.left||
			p1[j].right>rectangle.right||p1[j].top<rectangle.top)
		{
			show2[j]=false;
		}	
	}
	
}

void CSinView::OnInitialUpdate() 
{
	CView::OnInitialUpdate();
	
	// TODO: Add your specialized code here and/or call the base classCView::OnInitialUpdate();
	GetClientRect(&rectClient);	
	rectangle.left   =   rectClient.right/8;
	rectangle.right  =   rectClient.right/8*7;
	rectangle.top    =   rectClient.bottom/6;
    rectangle.bottom =   rectClient.bottom/6*5;
	Count2=0;
	Count1=0;
	for(int i=0;i<20;i++)
	{
		show1[i]=false;
		show2[i]=false;
	}
	SetTimer(1,100,NULL);
}
