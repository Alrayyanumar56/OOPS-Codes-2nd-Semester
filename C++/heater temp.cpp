#include<iostream>
#include<string>
using namespace std;
class Heater {
    int temp;
public:
    Heater() {
        temp = 25;
    }

    void warmer() {
        temp += 5;
    }

    void cooler() {
        temp -= 5;
    }

    int getTemperature() const {
        return temp;
    }
};
int main() {
    Heater heat;
    int choice;

    cout << "Default Temp is 25 Degrees Celsius" << endl;
    cout << "Want to increase or decrease temp by 5?" << endl;
    cout << "1. Warmer" << endl << "2. Cooler" << endl;
    cout << "Choose 1 or 2: ";
    cin >> choice;

    if (choice == 1) {
        heat.warmer();
    } else if (choice == 2) {
        heat.cooler();
    } else {
        cout << "Invalid choice!" << endl;
        return 1;
    }
    cout << "Temperature: " << heat.getTemperature() << "°C" << endl;
    return 0;
}

