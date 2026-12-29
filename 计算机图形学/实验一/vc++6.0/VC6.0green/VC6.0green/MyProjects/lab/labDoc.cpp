// labDoc.cpp : implementation of the CLabDoc class
//

#include "stdafx.h"
#include "lab.h"

#include "labDoc.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLabDoc

IMPLEMENT_DYNCREATE(CLabDoc, CDocument)

BEGIN_MESSAGE_MAP(CLabDoc, CDocument)
	//{{AFX_MSG_MAP(CLabDoc)
		// NOTE - the ClassWizard will add and remove mapping macros here.
		//    DO NOT EDIT what you see in these blocks of generated code!
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CLabDoc construction/destruction

CLabDoc::CLabDoc()
{
	// TODO: add one-time construction code here

}

CLabDoc::~CLabDoc()
{
}

BOOL CLabDoc::OnNewDocument()
{
	if (!CDocument::OnNewDocument())
		return FALSE;

	// TODO: add reinitialization code here
	// (SDI documents will reuse this document)

	return TRUE;
}



/////////////////////////////////////////////////////////////////////////////
// CLabDoc serialization

void CLabDoc::Serialize(CArchive& ar)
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
// CLabDoc diagnostics

#ifdef _DEBUG
void CLabDoc::AssertValid() const
{
	CDocument::AssertValid();
}

void CLabDoc::Dump(CDumpContext& dc) const
{
	CDocument::Dump(dc);
}
#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CLabDoc commands
