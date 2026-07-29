#include<bits/stdc++.h>
using namespace std;
int main()
{
    int n, count = 0;
    cout << "Enter a number: ";
    cin >> n;
    if(n==0)
    {
        return 0;
    }
    string s= "";
    while(n>0)
    {
        s+=to_string(n%2);
        n/=2;
    }
    reverse(s.begin(), s.end());
}