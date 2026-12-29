// sinDoc.cpp : implementation of the CSinDoc class
//

#include "stdafx.h"
#include "sin.h"

#include "sinDoc.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CSinDoc

IMPLEMENT_DYNCREATE(CSinDoc, CDocument)

BEGIN_MESSAGE_MAP(CSinDoc, CDocument)
	//{{AFX_MSG_MAP(CSinDoc)
		// NOTE - the ClassWizard will add and remove mapping macros here.
		//    DO NOT EDIT what you see in these blocks of generated code!
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CSinDoc construction/destruction

CSinDoc::CSinDoc()
{
	// TODO: add one-time construction code here

}

CSinDoc::~CSinDoc()
{
}

BOOL CSinDoc::OnNewDocument()
{
	if (!CDocument::OnNewDocument())
		return FALSE;

	// TODO: add reinitialization code here
	// (SDI documents will reuse this document)

	return TRUE;
}



/////////////////////////////////////////////////////////////////////////////
// CSinDoc serialization

void CSinDoc::Serialize(CArchive& ar)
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
// CSinDoc diagnostics

#ifdef _DEBUG
void CSinDoc::AssertValid() const
{
	CDocument::AssertValid();
}

void CSinDoc::Dump(CDumpContext& dc) const
{
	CDocument::Dump(dc);
}
#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CSinDoc commands
