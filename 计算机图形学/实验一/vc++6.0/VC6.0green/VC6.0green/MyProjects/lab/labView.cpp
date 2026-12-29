// labView.cpp : implementation of the CLabView class
//

#include "stdafx.h"
#include "lab.h"

#include "labDoc.h"
#include "labView.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLabView

IMPLEMENT_DYNCREATE(CLabView, CView)

BEGIN_MESSAGE_MAP(CLabView, CView)
	//{{AFX_MSG_MAP(CLabView)
		// NOTE - the ClassWizard will add and remove mapping macros here.
		//    DO NOT EDIT what you see in these blocks of generated code!
	//}}AFX_MSG_MAP
	// Standard printing commands
	ON_COMMAND(ID_FILE_PRINT, CView::OnFilePrint)
	ON_COMMAND(ID_FILE_PRINT_DIRECT, CView::OnFilePrint)
	ON_COMMAND(ID_FILE_PRINT_PREVIEW, CView::OnFilePrintPreview)
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CLabView construction/destruction

CLabView::CLabView()
{
	// TODO: add construction code here

}

CLabView::~CLabView()
{
}

BOOL CLabView::PreCreateWindow(CREATESTRUCT& cs)
{
	// TODO: Modify the Window class or styles here by modifying
	//  the CREATESTRUCT cs

	return CView::PreCreateWindow(cs);
}

/////////////////////////////////////////////////////////////////////////////
// CLabView drawing

void CLabView::OnDraw(CDC* pDC)
{
	CLabDoc* pDoc = GetDocument();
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
// CLabView printing

BOOL CLabView::OnPreparePrinting(CPrintInfo* pInfo)
{
	// default preparation
	return DoPreparePrinting(pInfo);
}

void CLabView::OnBeginPrinting(CDC* /*pDC*/, CPrintInfo* /*pInfo*/)
{
	// TODO: add extra initialization before printing
}

void CLabView::OnEndPrinting(CDC* /*pDC*/, CPrintInfo* /*pInfo*/)
{
	// TODO: add cleanup after printing
}

/////////////////////////////////////////////////////////////////////////////
// CLabView diagnostics

#ifdef _DEBUG
void CLabView::AssertValid() const
{
	CView::AssertValid();
}

void CLabView::Dump(CDumpContext& dc) const
{
	CView::Dump(dc);
}

CLabDoc* CLabView::GetDocument() // non-debug version is inline
{
	ASSERT(m_pDocument->IsKindOf(RUNTIME_CLASS(CLabDoc)));
	return (CLabDoc*)m_pDocument;
}
#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CLabView message handlers
