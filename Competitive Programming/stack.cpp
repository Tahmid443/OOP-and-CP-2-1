#include <bits/stdc++.h>
using namespace std;

#define MAX 100

class Stack{
    private:
        int arr[MAX];
        int top;
    public:
        Stack(){
            top = -1;
        }
        bool isEmpty(){
            return top == -1;
        }
        bool isFull(){
            return top == MAX - 1;
        }
        void push(int val){
            if(isFull()){
                cout << "Stack overflow!" << endl;
                return;
            }
            top++;
            arr[top] = val;
            cout << val << " pushed in stack successfully!" << endl;
        }
        void pop(){
            if(isEmpty()){
                cout << "Stack underflow!" << endl;
                return;
            }
            cout << arr[top] << " popped successfully!" << endl;
            top--;
        }
        void peek(){
            if(isEmpty()){
                cout << "Stack is empty!" << endl;
                return;
            }
            cout << "Peek element: " << arr[top] << endl;
        }
        void display(){
            if(isEmpty()){
                cout << "Stack is empty!" << endl;
                return;
            }
            cout << "Stack from top to bottom:" << endl;
            for(int i = top; i>=0; i--){
                cout << arr[i] << endl;
            }
        }
        void clear(){
            top = -1;
            cout << "Stack is clear" << endl;
        }
        void size(){
            cout << "Size of stack: " << top + 1 << endl;
        }
};

int main(){
    Stack s;
    int val,choice;
    do{
        cout << "\n==== Stack Menu ====\n" << endl;
        cout << "1. Push" << endl; 
        cout << "2. Pop" << endl; 
        cout << "3. Peek" << endl; 
        cout << "4. Display" << endl; 
        cout << "5. Is Full?" << endl; 
        cout << "6. Is Empty?" << endl; 
        cout << "7. Size" << endl; 
        cout << "8. Clear Stack" << endl; 
        cout << "0. Exit" << endl; 
        cout << endl;
        cout << "Enter your choice: ";
        cin >> choice;
        switch(choice){
            case 1:
                cout << "Enter value: ";
                cin >> val;
                s.push(val);
                break;
            case 2:
                s.pop();
                break;
            case 3:
                s.peek();
                break;
            case 4:
                s.display();
                break;
            case 5:
                cout<<(s.isFull() ? "Stack is full!" : "Stack is not full!") <<endl;
                break;
            case 6:
                cout<<(s.isEmpty() ? "Stack is empty!" : "Stack is not empty!")<<endl;
                break;
            case 7:
                s.size();
                break;
            case 8:
                s.clear();
                break;
            case 0:
                cout << "System Terminated!" << endl;
                break;
            default:
                cout << "Invalid choice!" << endl;
        }

    }while(choice!=0);

    return 0;
}