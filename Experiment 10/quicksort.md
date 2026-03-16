\#include<iostream>

using namespace std;

###### int partition(int arr\[],int si,int ei){

    int pivotelement=arr\[(si+ei)/2];//selecting the first element of the array as pivot//but now we will select the randomize pivot \[oint in orf=der to reduce the tie complexity to o(nlogn)]

    //finding the pivotidx where the pivotelement can be fixed

    int count=0;

    for(int i=si;i<=ei;i++){

        if(i==(si+ei)/2) continue; //cause we arent going to condier the point whihc we have already taken as the pivot

        if(arr\[i]<=pivotelement) count++;

    }

    int pivotidx=si+count;

    //swapping the si which i have consider as the pivot we will assigne it correct space by swapping the si with pivotidx

    swap(arr\[(si+ei)/2],arr\[pivotidx]);

    //main swapping ,by checking the pivots left side should be less than pivot and the right one greater than pivot

    int i=si;

    int j=ei;

    while(i<pivotidx \&\& j>pivotidx){

        if(arr\[i]<=pivotelement) i++;

        if(arr\[j]>pivotelement) j--;

        else if(arr\[i]>pivotelement \&\& arr\[j]<=pivotelement) {

            swap(arr\[i],arr\[j]);

            i++;

            j--;

        }

    }

    return pivotidx;

}

void quicksort(int arr\[],int si,int ei){

    //basecase

    if(si>=ei) return;

    int pi=partition(arr,si,ei);

    quicksort(arr,si,pi-1);

    quicksort(arr,pi+1,ei);

}

int main(){

    int arr\[]={5,6,7,4,8,3};

    int n=sizeof(arr)/sizeof(arr\[0]);

    for(int i=0;i<n;i++){

        cout<<arr\[i]<<" ";

    }

    quicksort(arr,0,n-1);

    cout<<endl;

    for(int i=0;i<n;i++){

        cout<<arr\[i]<<" ";

    }

}

