#include <iostream>
#include <string>
using namespace std;
class Student_data{
	int ID;
	string Name;
	string Grade;
	  public:
	  	
	  	void Display_prompt()
	  	{
	  		cout<<"Enter ID, Name and Grade Respectively "<<endl;
	  		cin>>ID;
	  		cin.ignore();
	  		getline(cin,Name);
	  		getline(cin,Name);
	  		
		  }
		void Display_info()
		{
			cout<<"ID: "<<ID<<endl<<"Name of Student: "<<Name<<endl<<"Grade of Student: "<<Grade<<endl;
		}
};
int main()
{
	Student_data Student[100];
	for(int i=0;i<100;i++)
	{
		cout<<"Enter the details for Student NO: "<<i+1<<endl;
		Student[i].Display_prompt();
	}
	for(int i=0;i<100;i++)
	{
		cout<<"Info of Student No: "<<i+1<<endl;
		Student[i].Display_info();
	}
}














