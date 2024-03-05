/**
   @file Ordenación por burbuja
*/

#include <iostream>
#include <ctime>
#include <cstdlib>
#include <climits>
#include <cassert>

using namespace std;

/* ************************************************************ */
/*  Método de ordenación por burbuja  */

inline void burbuja(int T[], int num_elem);
static void burbuja_lims(int T[], int inicial, int final);

inline void burbuja(int T[], int num_elem)
{
    burbuja_lims(T, 0, num_elem);
}

static void burbuja_lims(int T[], int inicial, int final)
{
    int i, j;
    int aux;
    for (i = inicial; i < final - 1; i++)
        for (j = final - 1; j > i; j--)
            if (T[j] < T[j - 1])
            {
                aux = T[j];
                T[j] = T[j - 1];
                T[j - 1] = aux;
            }
}

int main(int argc, char *argv[])
{
    if (argc != 2)
    {
        cerr << "Uso: " << argv[0] << " <tamaño del vector>" << endl;
        return 1;
    }

    int n = atoi(argv[1]);

    int *T = new int[n];
    assert(T);

    srandom(time(0));

    for (int i = 0; i < n; i++)
    {
        T[i] = random();
    }

    burbuja(T, n);

    delete[] T;

    return 0;
}
