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
	// TODO: add draw code for native data here
	CPen penNew,*ppenOld;
	penNew.CreatePen(PS_SOLID,2,RGB(255,0,255));
	ppenOld=pDC->SelectObject(&penNew);
	pDC->Rectangle(kuang);
	pDC->SelectObject(ppenOld);


	CBrush brushRed,*pbrushOld;
	brushRed.CreateSolidBrush(RGB(0,0,255));
	pbrushOld=pDC->SelectObject(&brushRed);
	for (int i=0;i<=rpaoCount;i++)
	{
		if(showr[i]==true)
			pDC->Ellipse(rpao[i]);
	}
	pDC->SelectObject(pbrushOld);

//////////////////////////////////////////////////////////////
    CBrush brushGreen,*pbrushOld1;
	brushGreen.CreateSolidBrush(RGB(255,255,0));
	pbrushOld1=pDC->SelectObject(&brushGreen);
	for (int j=0;j<=gpaoCount;j++)
	{
		if(showg[j]==true)
			pDC->Ellipse(gpao[j]);
	}
	pDC->SelectObject(pbrushOld1);
	CString s;
	s.Format("ю╤и╚ещещ:  %d",rpaoCount);
	pDC->TextOut(rectClient.left/8*7+100,rectClient.top/5,s);
	CString s1;
	s1.Format("╩фи╚ещещ:  %d",gpaoCount);
	pDC->TextOut(rectClient.left/8*7+100,rectClient.top/4+20,s1);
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
	if(kuang.PtInRect(point))
	{
		int r=rand()%10+10;
		if(rpaoCount<MAX_BUBBLE)
		{
			showr[rpaoCount]=true;
			CRect rect(point.x-r,point.y-r,point.x+r,point.y+r);		
			rpao[rpaoCount]=rect;
			rpaoCount++;
			CRect text(rectClient.left/8*7,rectClient.top,
						rectClient.left/8*7+500,rectClient.top+50);
			InvalidateRect(text,TRUE);
		}
		InvalidateRect(rpao[rpaoCount],TRUE);
	}
}	
			

void CSinView::OnRButtonDown(UINT nFlags, CPoint point) 
{
	// TODO: Add your message handler code here and/or call default
	
	CView::OnRButtonDown(nFlags, point);
	if(kuang.PtInRect(point))
	{
		int r=rand()%10+10;
		if(gpaoCount<MAX_BUBBLE)
		{
			showg[gpaoCount]=true;
			
			gpao[gpaoCount]=CRect(point.x-r,point.y-r,point.x+r,point.y+r);
			gpaoCount++;
			CRect text(rectClient.left/8*7+50,rectClient.top,
						rectClient.left/8*7+500,rectClient.top+100);
			InvalidateRect(text,TRUE);
		}
		InvalidateRect(gpao[gpaoCount],TRUE);
	}
}

void CSinView::OnTimer(UINT nIDEvent) 
{
	// TODO: Add your message handler code here and/or call default
	CView::OnTimer(nIDEvent);
	for(int i=0;i<rpaoCount;i++)
	{
		if(showr[i]=true)
		{
			InvalidateRect(rpao[i],FALSE);
			rpao[i].top+=5;
			rpao[i].bottom+=7;
			rpao[i].left-=1;
			rpao[i].right+=1;
			InvalidateRect(rpao[i],FALSE);
		}
		if(rpao[i].bottom>kuang.bottom||rpao[i].left<kuang.left||
			rpao[i].right>kuang.right||rpao[i].top<kuang.top)
		{
			showr[i]=false;
		}	
	}

/////////////////////////////////////////////////////////////////
	for(int j=0;j<gpaoCount;j++)
	{
		if(showg[j]==true)
		{
			InvalidateRect(gpao[j],FALSE);
			gpao[j].top-=7;
			gpao[j].bottom-=5;
			gpao[j].left-=1;
			gpao[j].right+=1;
			InvalidateRect(gpao[j],FALSE);
		}
		if(gpao[j].bottom>kuang.bottom||gpao[j].left<kuang.left||
			gpao[j].right>kuang.right||gpao[j].top<kuang.top)
		{
			showg[j]=false;
		}	
	}
	
}

void CSinView::OnInitialUpdate() 
{
	CView::OnInitialUpdate();
	
	// TODO: Add your specialized code here and/or call the base classCView::OnInitialUpdate();
	GetClientRect(&rectClient);	
	kuang.left   =   rectClient.right/8;
	kuang.right  =   rectClient.right/8*7;
	kuang.top    =   rectClient.bottom/6;
    kuang.bottom =   rectClient.bottom/6*5;
	rpaoCount=0;
	gpaoCount=0;
	for(int i=0;i<20;i++)
	{
		showr[i]=false;
		showg[i]=false;
	}
	SetTimer(1,100,NULL);
}
