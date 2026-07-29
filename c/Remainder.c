#include<stdio.h>
int main()
{
    int a,b,r;
    scanf("%d %d",&a, &b);
    if(a>b)
    {
        r=a%b;
        printf("%d",r);
    }  
    else{
        printf("The first number should be greater than the second number.\n");
    }  
    return 0;
    
}