import math
import bisect

t = [0.0]*200010
v = []

def query(l,r):
    a=bisect.bisect_left(v,l)
    b=bisect.bisect_right(v,r)
    return b-a

def solve():
    global v
    n,q=map(int, input().split())
    v=[]
    p=dict()
    for i in range(1, n+1):
        x,y=map(int, input().split())
        if x==0:
            y=y/abs(y)
        elif y==0:
            x=x/abs(x)
        else:
            g=math.gcd(abs(x), abs(y))
            x/=g
            y/=g
        t[i]=math.atan2(y,x)
        v.append(t[i])
        if t[i] not in p:
            p[t[i]]=1
        else:
            p[t[i]]+=1
    v.sort()
    for _ in range(q):
        l,r=map(int, input().split())
        b=t[l]
        c=t[r]
        if b==c:
            print(p[b])
        elif b>c:
            print(query(c,b))
        else:
            print(query(-3.15,b)+query(c,3.15))

if __name__ == "__main__":
    solve()