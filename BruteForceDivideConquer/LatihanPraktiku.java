public class LatihanPraktiku {
    static int nilaiUtsTinggiDC(int arr[], int a, int b){
        if (a==b) {
            return arr[b];
        }
        int mid = (a + b) /2;
        int lMax = nilaiUtsTinggiDC(arr, a, mid);
        int rMax = nilaiUtsTinggiDC(arr, mid + 1, b);
        if (lMax > rMax) {
            return lMax;
        } else {
            return rMax;
        }
    }
    static int nilaiUasRendahDC(int arr[], int a, int b){
        if (a == b) {
            return arr[b];
        }
        int mid = (a + b) /2;
        int lMin = nilaiUasRendahDC(arr, a, mid);
        int rMin = nilaiUasRendahDC(arr, mid + 1, b);
        if (lMin < rMin) {
            return lMin;
        } else {
            return rMin;
        }
    }
    static double rataRataUas(int arr[]){
        double total = 0;
        for (int i = 0; i < arr.length; i++) {
            total += arr[i];
        }
        return total / arr.length;
    }
}
