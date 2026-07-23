#include <stdio.h>
int main() {
    int arr[] = {10, 20, 30, 40, 50};
    int n = 5, key = 40;
    int low=0, high=n-1, mid;
    
    while(low <= high) {
        mid = (low + high)/2;
        if(arr[mid] == key) {
            printf("Found at index %d", mid);
            return 0;
        }
        else if(arr[mid] < key) low = mid + 1;
        else high = mid - 1;
    }
    printf("Not Found");
    return 0;
}
