#include <iostream>
#include <string>
using namespace std;
class SmartPhone{
private:
    string brand;
    string model;
    int pinCode;

public:
    SmartPhone(string b, string m){
        brand=b;
        model=m;
        pinCode=0000;
        cout<<"Phone "<<brand<<" "<<model<<endl;
    }

    void setPinCode(){
        int code;
        cout<<"Enter a 4-digit PIN: ";
        cin>>code;
        if(code>=1000 && code<=9999){
            pinCode=code;
            cout<<"PIN set successfully."<<endl;
        }else{
            cout<<"Invalid PIN! PIN must be exactly 4 digits."<<endl;
        }
    }

    void unlockPhone(){
        int code, attempts=3;
        while(attempts>0){
            cout<<"Enter PIN to unlock ("<< attempts<<" tries left): ";
            cin>>code;
            if(code==pinCode){
                cout<<"Phone unlocked successfully!"<<endl;
                return;
            }else{
                cout<<"Incorrect PIN!"<<endl;
                attempts--;
            }
        }
        cout<<"Phone locked. Tries used."<<endl;
    }
};

int main(){
    SmartPhone myPhone("Samsung", "Galaxy S22");
    myPhone.setPinCode();
    myPhone.unlockPhone();
}

