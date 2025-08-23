#include <iostream>
#include <cstring>
using namespace std;

// Define a structure to hold a string and its length
struct StringData {
    char str[100];  // Array to store the string
    int length;     // Length of the string
};

int main() {
    int n;
    cout << "How many strings would you like to input? ";
    cin >> n;

    // Array of structures to store the strings and their lengths
    StringData strings[n];
    cin.ignore(); // Clear the input buffer

    // Input strings from the user and calculate their lengths
    for (int i = 0; i < n; i++) {
        cout << "Enter string " << i + 1 << " (max 100 characters): ";
        cin.getline(strings[i].str, 100); // Get the string from user
        strings[i].length = strlen(strings[i].str); // Calculate its length
    }

    // Perform bubble sort to arrange strings by length in descending order
    for (int i = 0; i < n - 1; i++) {
        for (int j = 0; j < n - i - 1; j++) {
            if (strings[j].length < strings[j + 1].length) {
                // Swap the lengths
                int tempLength = strings[j].length;
                strings[j].length = strings[j + 1].length;
                strings[j + 1].length = tempLength;

                // Swap the corresponding strings
                char tempString[100];
                strcpy(tempString, strings[j].str);
                strcpy(strings[j].str, strings[j + 1].str);
                strcpy(strings[j + 1].str, tempString);
            }
        }
    } 
    // Display the string with the longest length
    cout << "The longest string is: " << strings[0].str << endl;
    cout << "Its length is: " << strings[0].length << endl;

    return 0;
}

