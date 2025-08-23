#include <iostream>
#include <string>
using namespace std;
class Student{
private:
    string name;
    string rollNumber;
    float cgpa;

public:
    Student(string n,string roll,float gpa){
        name=n;
        rollNumber=roll;
        if(gpa>=0.0 && gpa<=4.0){
            cgpa=gpa;
        }
		else{
            cgpa=0.0;
            cout<<"Invalid CGPA for "<<name<<endl;
        }
    }
    void display(){
        cout<<"Name: "<<name<<endl;
        cout<<"Roll Number: "<<rollNumber<<endl;
        cout<<"CGPA: "<<cgpa<<endl;}
};
int main(){
    Student s1("Ali", "63099", 3.5);
    Student s2("Ahmed", "63098", 4.2);
    cout << "Student 1 Details:" << endl;
    s1.display();
    cout << endl;
    cout << "Student 2 Details:" << endl;
    s2.display();
}
