class Consumer implements Runnable {
    private Product product;
    private int n;

    public Consumer(Product product, int n) {
        this.product = product;
        this.n = n;
    }

    @Override
    public void run() {
        for (int i = 0; i < n; i++) {
            product.get();
        }
    }
}
