#include<stdio.h>
 void BubbleSort();
    void SelectionSort();
    void InsertionSort();
int main()
{
    printf("Enter the type of SORTING: 1. Bubble Sort, 2. Selection Sort, 3. Insertion Sort\n");
    int choice;
    scanf("%d", &choice);
    switch (choice) {
        case 1:
            BubbleSort();
            break;
        case 2:
            SelectionSort();
            break;
        case 3:
            InsertionSort();
            break;
        default:
            printf("Invalid choice\n");
    }
     return 0;
}
     void BubbleSort() {
        int arr[100], n, i, j, temp;
        printf("Enter number of elements: ");
        scanf("%d", &n);
        printf("Enter %d elements: ", n);
        for (i = 0; i < n; i++) {
            scanf("%d", &arr[i]);
        }
        for (i = 0; i < n-1; i++) {
            for (j = 0; j < n-i-1; j++) {
                if (arr[j] > arr[j+1]) {
                    temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        printf("Sorted array: ");
            for (i=0;i<n;i++) {
                printf("%d ", arr[i]);
            }
        printf("\n");
    }
     void SelectionSort() {
        int arr[100], n, i, j, min_idx, temp;
        printf("Enter number of elements: ");
        scanf("%d", &n);
        printf("Enter %d elements: ", n);
         for (i = 0; i < n; i++) {
            scanf("%d", &arr[i]);
        }
        for (i = 0; i < n-1; i++) {
            min_idx = i;
            for (j = i+1; j < n; j++) {
                if (arr[j] < arr[min_idx]) {
                    min_idx = j;
                }
            }
            temp = arr[min_idx];
            arr[min_idx] = arr[i];
            arr[i] = temp;
        }
            printf("Sorted array: ");
            for (i=0;i<n;i++) {
                printf("%d ", arr[i]);
            }
            printf("\n");
    }
        void InsertionSort() {
        int arr[100], n, i, j, key;
        printf("Enter number of elements: ");
        scanf("%d", &n);
        printf("Enter %d elements: ", n);
        for (i = 0; i < n; i++) {    
            scanf("%d", &arr[i]);
        }
        for (i = 1; i < n; i++) {
            key = arr[i];
            j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            arr[j + 1] = key;
        }
        printf("Sorted array: ");
        for (i = 0; i < n; i++) {           
            printf("%d ", arr[i]);
        }
        printf("\n");
    }
  