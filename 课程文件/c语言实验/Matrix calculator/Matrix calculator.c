#include <stdio.h>
#include <stdlib.h>
#include <math.h>
#define MAX 20  //最大计算阶数，可以更改
//函数声明

double DET(double arr1[MAX][MAX], int n);
double Minor(double arr1[MAX][MAX], int i, int n);
int rank(int arr1[MAX][MAX],int n);
void Gauss(int arr1[MAX][MAX], int n);

double DET(double arr1[MAX][MAX], int n)
{
	int i;
	double M,sum = 0;//i是第一行的列指标，M是余子式的值，sum是行列式的计算值
	if (n == 1)
    {
        //一阶行列式直接得出结果
		return arr1[0][0];
    }
	else if (n > 1)
	{
		for (i = 0; i < n; i++)//按第一行展开
		{
			M = Minor(arr1, i, n);
			sum += pow(-1, i + 2) * arr1[0][i] * M;
		}
	}
	sum=sum*1.0;
	return sum;
}
double Minor(double arr1[MAX][MAX],int i,int n)
{
	int  j, k,result;
	double arr2[MAX][MAX];

	//以下为构造余子式的过程。
		for (j = 0; j < n - 1; j++)
		{
			for (k = 0; k < n - 1; k++)
			{
				if (k < i)
                {
                    arr2[j][k] = arr1[j + 1][k];
                }

				else if (k >= i)
                {
                    arr2[j][k] = arr1[j + 1][k + 1];
                }

			}
		}

	return DET(arr2, n - 1);//构造完后，余子式是一个新的行列式，返回DET函数进行计算。
}

int rank(int arr1[MAX][MAX],int n)
{
    int i,j,k;
	float temp;
	int r=0,d=0; //r表示秩，d表示当前正在哪一行。
	for(i=0;i<n;i++)
	{
		k=d;                            /*a[i][i] a[i+1][i] ... a[n][i]中绝对值最大的行位置*/
		for(j=d+1;j<n;j++)
			if(fabs(arr1[k][i])<fabs(arr1[j][i]))
            {
                k=j;
            }

		if(k!=d)                     /*交换第i行和第k行，行列式该变号*/
		{
			for(j=i;j<n;j++)
			{
				temp=arr1[d][j];
			    arr1[d][j]=arr1[k][j];
		 	    arr1[k][j]=temp;
			}
		}
		if(arr1[d][i]==0)            /*当a[i][i]为零是时，行列式为零*/
		{
			continue;
		}
		else
		{
			r=r+1;
			for(j=0;j<n;j++)
			{
				if(j!=d)
				{
					temp=-1*arr1[j][i]/arr1[d][i];
					for(k=i;k<n;k++)
						arr1[j][k]=arr1[j][k]+temp*arr1[d][k];
				 }
			 }
			temp=arr1[d][i];
			for(j=i;j<n;j++)
				arr1[d][j]=arr1[d][j]/temp;
		}
		d=d+1;
		if(d>=n)
        {
            break;
        }

	}
 	return(r);
}
void Gauss(int arr1[MAX][MAX], int n)
{
    float B[n][n];
	int i, j, k;
	float max, temp;
	float t[n][n];                //临时矩阵
	//将A矩阵存放在临时矩阵t[n][n]中
	for (i = 0; i < n; i++)
	{
		for (j = 0; j < n; j++)
		{
			t[i][j] = arr1[i][j];
		}
	}
	//初始化B矩阵为单位阵
	for (i = 0; i < n; i++)
	{
		for (j = 0; j < n; j++)
		{
			B[i][j] = (i == j) ? (float)1 : 0;
		}
	}
	for (i = 0; i < n; i++)
	{
		//寻找主元
		max = t[i][i];
		k = i;
		for (j = i + 1; j < n; j++)
		{
			if (fabs(t[j][i]) > fabs(max))
			{
				max = t[j][i];
				k = j;
			}
		}
		//如果主元所在行不是第i行，进行行交换
		if (k != i)
		{
			for (j = 0; j < n; j++)
			{
				temp = t[i][j];
				t[i][j] = t[k][j];
				t[k][j] = temp;
				//B伴随交换
				temp = B[i][j];
				B[i][j] = B[k][j];
				B[k][j] = temp;
			}
		}
		//判断主元是否为0, 若是,则矩阵A不是满秩矩阵,不存在逆矩阵
		if (t[i][i] == 0)
		{
			printf("There is no inverse matrix!");
		}
		//消去A的第i列除去i行以外的各行元素
		temp = t[i][i];
		for (j = 0; j < n; j++)
		{
			t[i][j] = t[i][j] / temp;        //主对角线上的元素变为1
			B[i][j] = B[i][j] / temp;        //伴随计算
		}
		for (j = 0; j < n; j++)        //第0行->第n行
		{
			if (j != i)                //不是第i行
			{
				temp = t[j][i];
				for (k = 0; k < n; k++)        //第j行元素 - i行元素*j列i行元素
				{
					t[j][k] = t[j][k] - t[i][k] * temp;
					B[j][k] = B[j][k] - B[i][k] * temp;
				}
			}
		}
	}
	for(j=0;j<n;j++)
    {
        for(k=0;k<n;k++)
        {
            printf("%.1lf",B[j][k]);
        }
        printf("\n");
    }
}
void mali(int arr1[MAX][MAX],int n)
{
    int i,j;
    int b[n][n];
    for(i=0;i<n;i++)
    {
        for(j=0;j<n;j++)
        {
             b[i][j]=arr1[i][j];
        }
    }

    int k;
    int r;
    int c[n][n];
    for(k=0;k<n;k++)
    {
        for(r=0;r<n;r++)
        {
            c[r][k]=b[k][r];
        }
    }

    for(k=0;k<n;k++)
    {
        for(r=0;r<n;r++)
        {
             printf("%d ",c[k][r]);
        }
       printf("\n");
    }
}


double dett(double *p,int n)
{
    if(n==1)
    {
        return *p;
    }
	if(n==2)
    {
		return *(p+3)*(*p)-*(p+1)*(*(p+2));
	}
	else{
		int q,k,i=0,num=0;
		int a= (n-1)*(n-1);
		double F[a];
		double sum=0;
		for(q=0;q<n;q++){
			i=0;
			num=0;
			for(k=0;k<n*n;k++)
            {
				if(k==n*i+q&&k<n*n)
				 {
                    i++;
                    continue;
                 }
				else if(k<n)
				{
                    continue;
                }
				else if(k<n*n)
                {
					F[num] = *(p+k);
					num++;
					continue;
				}
			}
		if(q%2==0) sum += *(p+q)*dett(F,n-1);
		else sum -= *(p+q)*dett(F,n-1);
		}
		return sum;
	}
}
void add()
{
    int m,n;
    int i,j;
    printf("请输入矩阵A的行数:\n");
    scanf("%d",&m);
    printf("请输入矩阵A的列数:\n");
    scanf("%d",&n);
    double A[m][n];
    printf("请输入矩阵A:\n");
    for(i=0;i<m;i++)
    {
        for(j=0;j<n;j++)
        {
            scanf("%lf",&A[i][j]);
        }
    }
    int p,q;
    printf("请输入矩阵B的行数:\n");
    scanf("%d",&p);
    printf("请输入矩阵B的列数:\n");
    scanf("%d",&q);
    double B[p][q];
    printf("请输入矩阵B:\n");
    for(i=0;i<m;i++)
    {
        for(j=0;j<n;j++)
        {
            scanf("%lf",&B[i][j]);
        }
    }
    if(m==p&&n==q)
    {
        double C[m][n];
        printf("A+B=\n");
        for(i=0;i<m;i++)
        {
            for(j=0;j<n;j++)
            {
                C[i][j]=A[i][j]+B[i][j];
            }
        }
        for(i=0;i<m;i++)
        {
            for(j=0;j<n;j++)
            {
                printf("%.1lf ",C[i][j]);
            }
            printf("\n");
        }
    }
    else
    {
        printf("error");
    }
}
void sub()
{
    int m,n;
    int i,j;
    printf("请输入矩阵A的行数:\n");
    scanf("%d",&m);
    printf("请输入矩阵A的列数:\n");
    scanf("%d",&n);
    double A[m][n];
    printf("请输入矩阵A:\n");
    for(i=0;i<m;i++)
    {
        for(j=0;j<n;j++)
        {
            scanf("%lf",&A[i][j]);
        }
    }
    int p,q;
    printf("请输入矩阵B的行数:\n");
    scanf("%d",&p);
    printf("请输入矩阵B的列数:\n");
    scanf("%d",&q);
    double B[p][q];
    printf("请输入矩阵B:\n");
    for(i=0;i<m;i++)
    {
        for(j=0;j<n;j++)
        {
            scanf("%lf",&B[i][j]);
        }
    }
    if(m==p&&n==q)
    {
        double C[m][n];
        printf("A-B=\n");
        for(i=0;i<m;i++)
        {
            for(j=0;j<n;j++)
            {
                C[i][j]=A[i][j]-B[i][j];
            }
        }
        for(i=0;i<m;i++)
        {
            for(j=0;j<n;j++)
            {
                printf("%.1lf ",C[i][j]);
            }
            printf("\n");
        }
    }
    else
    {
        printf("error");
    }
}
void mul()
{
    int m,n;
    int i,j;
    printf("请输入矩阵A的行数:\n");
    scanf("%d",&m);
    printf("请输入矩阵A的列数:\n");
    scanf("%d",&n);
    double A[m][n];
    printf("请输入矩阵A:\n");
    for(i=0;i<m;i++)
    {
        for(j=0;j<n;j++)
        {
            scanf("%lf",&A[i][j]);
        }
    }
    int p,q;
    printf("请输入矩阵B的行数:\n");
    scanf("%d",&p);
    printf("请输入矩阵B的列数:\n");
    scanf("%d",&q);
    double B[p][q];
    printf("请输入矩阵B:\n");
    for(i=0;i<m;i++)
    {
        for(j=0;j<n;j++)
        {
            scanf("%lf",&B[i][j]);
        }
    }
    if(n==p)
    {
        double C[m][q];
        for(i=0;i<m;i++)
        {
            for(j=0;j<q;j++)
            {
                int sum,t;
                sum=0;
                for(t=0;t<n;t++)
                {
                    sum=sum+A[i][t]*B[t][j];
                }
                C[i][j]=sum;
            }
        }
        printf("A*B=\n");
        for(i=0;i<m;i++)
        {
            for(j=0;j<q;j++)
            {
                printf("%.1lf ",C[i][j]);
            }
            printf("\n");
        }
    }
    else
    {
        printf("无法进行乘法运算");
    }
}
void AT()
{
    int m,n;
    int i,j;
    printf("请输入矩阵A的行数:\n");
    scanf("%d",&m);
    printf("请输入矩阵A的列数:\n");
    scanf("%d",&n);
    double A[m][n];
    printf("请输入矩阵A:\n");
    for(i=0;i<m;i++)
    {
        for(j=0;j<n;j++)
        {
            scanf("%lf",&A[i][j]);
        }
    }
    double B[n][m];
    for(j=0;j<n;j++)
    {
        for(i=0;i<m;i++)
        {
            B[j][i]=A[i][j];
        }
    }
    printf("A的转置=\n");
        for(j=0;j<n;j++)
        {
            for(i=0;i<m;i++)
            {
                printf("%.1lf ",B[j][i]);
            }
            printf("\n");
        }
}
double alc(double C[],int n,int i,int j)//代数余子式，n为方阵行列数
{
    int p,q,leng,d,t=0,h=0;
    leng=(n-1)*(n-1);
    double A[n][n];
    double F[leng];
    for(p=0;p<n;p++)
    {
        for(q=0;q<n;q++,h++)
        {
            A[p][q]=C[h];
        }
    }
    for(p=0;p<n;p++)
    {
        for(q=0;q<n;q++,h++)
        {
            if(p!=(i-1)&&q!=(j-1))
            {
                F[t]=A[p][q];
                t++;
            }
        }
    }
    d=dett(F,n-1)*pow(-1,(i+j));
    return d;
}
void AX()//A*
{
    int m,t,r;
    int i,j;
    printf("请输入方阵A的行列数:\n");
    scanf("%d",&m);
    t=m*m;
    r=0;
    double A[m][m];
    printf("请输入方阵A:\n");
    for(i=0;i<m;i++)
    {
        for(j=0;j<m;j++)
        {
            scanf("%lf",&A[i][j]);
        }
    }
    double B[m][m];
    double C[t];
    for(i=0;i<m;i++)
    {
        for(j=0;j<m;j++,r++)
        {
            C[r]=A[i][j];
        }
    }
    int p,q;
    for(p=0;p<m;p++)
    {
        for(q=0;q<m;q++)
        {
            B[q][p]=alc(C,m,q+1,p+1);
        }
    }
     printf("A*=\n");
        for(j=0;j<m;j++)
        {
            for(i=0;i<m;i++)
            {
                    printf("%.1lf ",B[j][i]);
            }
            printf("\n");
        }
}
void AN()//A-1
{
    int m,t,r;
    int i,j;
    printf("请输入方阵A的行列数:\n");
    scanf("%d",&m);
    t=m*m;
    r=0;
    double A[m][m];
    printf("请输入方阵A（整数）:\n");
    for(i=0;i<m;i++)
    {
        for(j=0;j<m;j++)
        {
            scanf("%lf",&A[i][j]);
        }
    }
    int z,e,u,number;
    number=m*m;
    double F[number];
    u=0;
    for(z=0;z<m;z++)
    {
        for(e=0;e<m;e++,u++)
        {
            F[u]=A[z][e];
        }
    }
    if(dett(F,m)==0)
    {
        printf("该矩阵不可逆\n");
    }
    else
    {
        double B[m][m];
        int p,q;
        for(p=0;p<m;p++)
        {
            for(q=0;q<m;q++)
            {
                B[p][q]=alc(F,m,q+1,p+1)/dett(F,m);
            }
        }
        printf("A^(-1)=\n");
        for(j=0;j<m;j++)
        {
            for(i=0;i<m;i++)
            {
                printf("%.1lf ",B[j][i]);
            }
            printf("\n");
        }
    }

}
void D()
{
    int hang,lie,p,q,m,i,j,r,t;
    printf("请输入方阵A的行列数:\n");
    scanf("%d",&m);
    printf("请输入元素的行坐标和列坐标\n");
    scanf("%d%d",&i,&j);
    double B[m-1][m-1];
    double A[m][m];
    printf("请输入方阵A:\n");
    for(r=0;r<m;r++)
    {
        for(t=0;t<m;t++)
        {
            scanf("%lf",&A[r][t]);
        }
    }
    for(hang=0;hang<m;hang++)
    {
        if(hang==i-1)
        {
            continue;
        }
        else if(hang<i-1)
        {
            p=hang;
        }
        else if(hang>i-1)
        {
            p=hang-1;
        }
        for(lie=0;lie<m;lie++)
        {
            if(lie==j-1)
            {
                continue;
            }
            else if(lie<j-1)
            {
                q=lie;
            }
            else if(lie>j-1)
            {
                q=lie-1;
            }
            B[p][q]=A[hang][lie];
        }
    }
    printf("该方阵的余子式为\n");
        for(r=0;r<2;r++)
        {
            for(t=0;t<2;t++)
            {
                    printf("%.1lf ",B[r][t]);
            }
            printf("\n");
        }
}
void det_()
{
    int m,i,j,x2;
    printf("请输入方阵A的行列数:\n");
    scanf("%d",&m);
    x2=m*m;
    double A[x2];
    printf("请输入矩阵A:\n");
    for(i=0;i<x2;i++)
    {
        scanf("%lf",&A[i]);
    }
    printf("该方阵行列式的值为\n");
    printf("%.1lf\n",dett(A,m));
}

int main()//主页面
{
    int n,c;
    c=1;
    while(c)
    {
        printf("***********************欢迎使用矩阵计算器***********************\n请选择你需要的功能然后输入功能前的序号：\n");
    printf("1.矩阵的加法\n2.矩阵的减法\n3.矩阵的乘法\n4.矩阵的转置\n5.伴随矩阵\n6.矩阵的逆\n7.行列式的余子式\n8.方阵的行列式\n");
    scanf("%d",&n);
    switch(n)
    {
        case 1:add();break;
        case 2:sub();break;
        case 3:mul();break;
        case 4:AT();break;
        case 5:AX();break;
        case 6:AN();break;
        case 7:D();break;
        case 8:det_();break;
    }
    printf("是否需要继续使用，继续使用输入1，结束输入0\n");
    scanf("%d",&c);
    }
    printf("***********************感谢使用***********************\n");
    return 0;
}
