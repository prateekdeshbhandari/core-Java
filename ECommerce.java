class ECommerce {

    String productNames[] = new String[26];
    int index;

    public boolean getProduct(String product) {
        boolean isAdded = false;

        if (product != null && !product.isEmpty()) {
            productNames[index] = product;
            index++;
            isAdded = true;
        } else {
            System.out.println(product + " invalid");
        }

        return isAdded;
    }

    public void printProducts() {
        for (String p : productNames) {
            System.out.println("Product name is: " + p);
        }
    }
}

