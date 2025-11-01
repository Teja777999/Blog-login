class Producer implements Runnable {
    private Product product;
    private int n;

    public Producer(Product product, int n) {
        this.product = product;
        this.n = n;
    }

    @Override
    public void run() {
        for (int i = 0; i < n; i++) {
            product.put(i);
        }
    }
}
