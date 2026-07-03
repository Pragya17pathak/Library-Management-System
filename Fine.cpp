#include <iostream>
#include "Library.h"

using namespace std;

int main()
{
    int days;

    cin >> days;

    cout << Library::calculateFine(days);

    return 0;
}