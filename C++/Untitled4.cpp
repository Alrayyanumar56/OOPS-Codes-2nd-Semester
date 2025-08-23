#include<iostream>
using namespace std;

int main()
{
    int arr[3][3];
    cout << "Enter 9 elements of a 2D array: " << endl;

    // Input elements of the array
    for (int i = 0; i < 3; i++) {
        for (int j = 0; j < 3; j++) {
            cin >> arr[i][j];
        }
    }

    cout << "\nDisplay in Matrix Form: " << endl;
    for (int i = 0; i < 3; i++) {
        for (int j = 0; j < 3; j++) {
            cout << "\t" << arr[i][j];
        }
        cout << endl;
    }

    // Flatten the array into a 1D array for easier sorting
    int temp[9];
    int index = 0;

    for (int i = 0; i < 3; i++) {
        for (int j = 0; j < 3; j++) {
            temp[index++] = arr[i][j];
        }
    }

    // Sort the 1D array
    for (int i = 0; i < 9; i++) {
        for (int j = i + 1; j < 9; j++) {
            if (temp[i] > temp[j]) {
                int sort = temp[i];
                temp[i] = temp[j];
                temp[j] = sort;
            }
        }
    }

    // Map the sorted 1D array back to the 2D array
    index = 0;
    for (int i = 0; i < 3; i++) {
        for (int j = 0; j < 3; j++) {
            arr[i][j] = temp[index++];
        }
    }

    // Display the sorted 2D array
    cout << "Sorted Array: " << endl;
    for (int i = 0; i < 3; i++) {
        for (int j = 0; j < 3; j++) {
            cout << "\t" << arr[i][j];
        }
        cout << endl;
    }

    return 0;
}
