// task1Doc.cpp : implementation of the CTask1Doc class
//

#include "stdafx.h"
#include "task1.h"

#include "task1Doc.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CTask1Doc

IMPLEMENT_DYNCREATE(CTask1Doc, CDocument)

BEGIN_MESSAGE_MAP(CTask1Doc, CDocument)
	//{{AFX_MSG_MAP(CTask1Doc)
		// NOTE - the ClassWizard will add and remove mapping macros here.
		//    DO NOT EDIT what you see in these blocks of generated code!
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CTask1Doc construction/destruction

CTask1Doc::CTask1Doc()
{
	// TODO: add one-time construction code here

}

CTask1Doc::~CTask1Doc()
{
}

BOOL CTask1Doc::OnNewDocument()
{
	if (!CDocument::OnNewDocument())
		return FALSE;

	// TODO: add reinitialization code here
	// (SDI documents will reuse this document)

	return TRUE;
}



/////////////////////////////////////////////////////////////////////////////
// CTask1Doc serialization

void CTask1Doc::Serialize(CArchive& ar)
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
// CTask1Doc diagnostics

#ifdef _DEBUG
void CTask1Doc::AssertValid() const
{
	CDocument::AssertValid();
}

void CTask1Doc::Dump(CDumpContext& dc) const
{
	CDocument::Dump(dc);
}
#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CTask1Doc commands
