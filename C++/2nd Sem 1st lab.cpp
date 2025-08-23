#include<iostream>
#include<string>
using namespace std;
struct month{
	int Rainfall;
	int H_Temp;
	int L_Temp;
	int A_Temp;
};
int main()
{
	month M[6];
	for(int i=1;i<=6;i++)
	{
		cout<<"Enter Rainfall of month "<<i<<":"<<endl;
		cin>>M[i].Rainfall;
		cout<<"Enter High Tempreature of month "<<i<<":"<<endl;
		cin>>M[i].H_Temp;
		cout<<"Enter Low Tempreature of month "<<i<<":"<<endl;
		cin>>M[i].L_Temp;
		cout<<"Enter Average Tempreature of month "<<i<<":"<<endl;
		cin>>M[i].A_Temp;
		}
		int T_Rainfall=0;
		int A_Rainfall;
		for(int i=0;i<6;i++)
		{
			T_Rainfall=T_Rainfall+M[i].Rainfall;
		}
		A_Rainfall=T_Rainfall/6;
		cout<<"Avg Rainfall: "<<A_Rainfall<<endl;
		for(int i=1;i<=6;i++)
		{
			cout<<"Month "<<i<<" Rainfall: "<<M[i].Rainfall<<endl;
			cout<<"Month "<<i<<" High Tempreature: "<<M[i].H_Temp<<endl;
			cout<<"Month "<<i<<" Low Tempreature: "<<M[i].L_Temp<<endl;
			cout<<"Month "<<i<<" Average Tempreature: "<<M[i].A_Temp<<endl;
		}
}
