// task2Doc.cpp : implementation of the CTask2Doc class
//

#include "stdafx.h"
#include "task2.h"

#include "task2Doc.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CTask2Doc

IMPLEMENT_DYNCREATE(CTask2Doc, CDocument)

BEGIN_MESSAGE_MAP(CTask2Doc, CDocument)
	//{{AFX_MSG_MAP(CTask2Doc)
		// NOTE - the ClassWizard will add and remove mapping macros here.
		//    DO NOT EDIT what you see in these blocks of generated code!
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CTask2Doc construction/destruction

CTask2Doc::CTask2Doc()
{
	// TODO: add one-time construction code here

}

CTask2Doc::~CTask2Doc()
{
}

BOOL CTask2Doc::OnNewDocument()
{
	if (!CDocument::OnNewDocument())
		return FALSE;

	// TODO: add reinitialization code here
	// (SDI documents will reuse this document)

	return TRUE;
}



/////////////////////////////////////////////////////////////////////////////
// CTask2Doc serialization

void CTask2Doc::Serialize(CArchive& ar)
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
// CTask2Doc diagnostics

#ifdef _DEBUG
void CTask2Doc::AssertValid() const
{
	CDocument::AssertValid();
}

void CTask2Doc::Dump(CDumpContext& dc) const
{
	CDocument::Dump(dc);
}
#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CTask2Doc commands
