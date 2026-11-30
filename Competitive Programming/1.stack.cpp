#include <bits/stdc++.h>
using namespace std;

#define MAX 100

class Stack{
private:
    int arr[MAX];
    int top;

public:
    //constructor
    Stack(){
        top = -1;
    }
    bool isEmpty(){
        return top == -1;
    }
    bool isFull(){
        return top == MAX - 1;
    }
    void push(int value){
        if(isFull()){
            cout << "Stack overflow!" << endl;
            return;
        }
        top++;
        arr[top] = value;
        cout << value << " pushed into stack" <<  endl;
    }
    void pop(){
        if(isEmpty()){
            cout << "Stack Underflow!" << endl;
            return;
        }
        cout << arr[top] << " popped from stack" << endl;
        top--;
    }
    void peek(){
        if(isEmpty()){
            cout << "Stack is empty!" << endl;
            return;
        }
        cout << "Top element: " << arr[top] << endl;
    }
    void display(){
        if(isEmpty()){
            cout << "Stack is empty!" << endl;
            return;
        }
        cout << "Stack elements (top to bottom):" << endl;
        for(int i = top; i>=0; i--){
            cout << arr[i] << endl;
        }
    }
    int size() {
        return top+1;
    }
    void clear(){
        top = -1;
        cout << "Stack Cleared successfully" << endl;
    }
};


int main(){
    Stack s;
    int choice,value;

    do {
        cout << "\n===== Stack Menu =====\n";
        cout << "1. Push" << endl;
        cout << "2. Pop" << endl;
        cout << "3. Peek" << endl;
        cout << "4. Display" << endl;
        cout << "5. size" << endl;
        cout << "6. Is empty?" << endl;
        cout << "7. Is full?" << endl;
        cout << "8. Clear Stack" << endl;
        cout << "0. Exit" << endl;

        cout << endl << "Enter your choice: ";
        cin >> choice;

        switch(choice){
            case 1:
                cout << "Enter value: ";
                cin >>value;
                s.push(value);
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
                cout << "Stack size: " << s.size() << endl;
            case 6:
                cout << (s.isEmpty() ? "Stack is empty!\n" : "Stack is not empty!\n");
                break;
            case 7:
                cout << (s.isFull() ? "Stack is full!\n" : "Stack is not full!\n");
                break;
            case 8:
                s.clear();
                break;
            case 0:
                cout << "Program terminated.\n";
                break;
            default:
                cout << "Invalid Choice!\n";
        }
    }while(choice!=0);

    return 0;
}