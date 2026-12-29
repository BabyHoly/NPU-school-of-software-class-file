// 1_1Doc.cpp : implementation of the CMy1_1Doc class
//

#include "stdafx.h"
#include "1_1.h"

#include "1_1Doc.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CMy1_1Doc

IMPLEMENT_DYNCREATE(CMy1_1Doc, CDocument)

BEGIN_MESSAGE_MAP(CMy1_1Doc, CDocument)
	//{{AFX_MSG_MAP(CMy1_1Doc)
		// NOTE - the ClassWizard will add and remove mapping macros here.
		//    DO NOT EDIT what you see in these blocks of generated code!
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CMy1_1Doc construction/destruction

CMy1_1Doc::CMy1_1Doc()
{
	// TODO: add one-time construction code here

}

CMy1_1Doc::~CMy1_1Doc()
{
}

BOOL CMy1_1Doc::OnNewDocument()
{
	if (!CDocument::OnNewDocument())
		return FALSE;

	// TODO: add reinitialization code here
	// (SDI documents will reuse this document)

	return TRUE;
}



/////////////////////////////////////////////////////////////////////////////
// CMy1_1Doc serialization

void CMy1_1Doc::Serialize(CArchive& ar)
{
	if (ar.IsStoring())
	{
		// TODO: add storing code here
	}
	else
	{
		// TODO: add loading code here
	}
}

/////////////////////////////////////////////////////////////////////////////
// CMy1_1Doc diagnostics

#ifdef _DEBUG
void CMy1_1Doc::AssertValid() const
{
	CDocument::AssertValid();
}

void CMy1_1Doc::Dump(CDumpContext& dc) const
{
	CDocument::Dump(dc);
}
#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CMy1_1Doc commands
