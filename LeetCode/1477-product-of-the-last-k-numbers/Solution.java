class ProductOfNumbers {
    private ArrayList<Integer> arr;
    public ProductOfNumbers() {
        arr = new ArrayList<>();
    }
    public void add(int num) {
        arr.add(num);
    }
    public int getProduct(int k) {
        int p=1;
        int size = arr.size()-1;
        for(int i=0;i<k;i++){
            p*=arr.get(size);
            size--;
        }
        return p;
    }
}

/**
 * Your ProductOfNumbers object will be instantiated and called as such:
 * ProductOfNumbers obj = new ProductOfNumbers();
 * obj.add(num);
 * int param_2 = obj.getProduct(k);
 */