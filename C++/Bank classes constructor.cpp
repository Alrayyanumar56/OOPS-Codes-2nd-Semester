#include<iostream>
#include<string>
using namespace std;
class BankAccount{
	int balance;
	
	public:
		BankAccount(){
			balance = 100000;
		}


public:
	
void display()
{
	cout<<"Opening Balance: "<<balance<<endl;
}

int deposit()
{
	int D_amount;
	cout<<"Enter The Deposit Amount: ";
	cin>>D_amount;
	balance=balance+D_amount;
	return balance;
}

int withdraw()
{
	int W_amount;
	cout<<"Enter The Deposit Amount: ";
	cin>>W_amount;
	balance=balance-W_amount;
	return balance;
}
	
};

int main()
{
	BankAccount bank;
	int choice;
	do{
		system("cls");
	bank.display();
	cout<<"1. Deposit \n2. Withdraw \n3.Exit "<<endl;
	cin>>choice;
	if(choice==1)
	{
		bank.deposit();
	}
	else if (choice==2)
	{
		bank.withdraw();
	}
	else{
		continue;
	}
	bank.display();
}
while(choice!=3);
}
