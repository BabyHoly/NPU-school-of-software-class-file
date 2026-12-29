// 1_2Doc.h : interface of the CMy1_2Doc class
//
/////////////////////////////////////////////////////////////////////////////

#if !defined(AFX_1_2DOC_H__96741329_3E3D_4C04_8337_98703CBFCAF9__INCLUDED_)
#define AFX_1_2DOC_H__96741329_3E3D_4C04_8337_98703CBFCAF9__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000


class CMy1_2Doc : public CDocument
{
protected: // create from serialization only
	CMy1_2Doc();
	DECLARE_DYNCREATE(CMy1_2Doc)

// Attributes
public:

// Operations
public:

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CMy1_2Doc)
	public:
	virtual BOOL OnNewDocument();
	virtual void Serialize(CArchive& ar);
	//}}AFX_VIRTUAL

// Implementation
public:
	virtual ~CMy1_2Doc();
#ifdef _DEBUG
	virtual void AssertValid() const;
	virtual void Dump(CDumpContext& dc) const;
#endif

protected:

// Generated message map functions
protected:
	//{{AFX_MSG(CMy1_2Doc)
		// NOTE - the ClassWizard will add and remove member functions here.
		//    DO NOT EDIT what you see in these blocks of generated code !
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_1_2DOC_H__96741329_3E3D_4C04_8337_98703CBFCAF9__INCLUDED_)
