// test1_2Doc.cpp : implementation of the CTest1_2Doc class
//

#include "stdafx.h"
#include "test1_2.h"

#include "test1_2Doc.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CTest1_2Doc

IMPLEMENT_DYNCREATE(CTest1_2Doc, CDocument)

BEGIN_MESSAGE_MAP(CTest1_2Doc, CDocument)
	//{{AFX_MSG_MAP(CTest1_2Doc)
		// NOTE - the ClassWizard will add and remove mapping macros here.
		//    DO NOT EDIT what you see in these blocks of generated code!
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CTest1_2Doc construction/destruction

CTest1_2Doc::CTest1_2Doc()
{
	// TODO: add one-time construction code here

}

CTest1_2Doc::~CTest1_2Doc()
{
}

BOOL CTest1_2Doc::OnNewDocument()
{
	if (!CDocument::OnNewDocument())
		return FALSE;

	// TODO: add reinitialization code here
	// (SDI documents will reuse this document)

	return TRUE;
}



/////////////////////////////////////////////////////////////////////////////
// CTest1_2Doc serialization

void CTest1_2Doc::Serialize(CArchive& ar)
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
// CTest1_2Doc diagnostics

#ifdef _DEBUG
void CTest1_2Doc::AssertValid() const
{
	CDocument::AssertValid();
}

void CTest1_2Doc::Dump(CDumpContext& dc) const
{
	CDocument::Dump(dc);
}
#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CTest1_2Doc commands
