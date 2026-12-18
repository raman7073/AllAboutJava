package com.raman.aihelp.corejava.chapterfour;

import java.util.Objects;

public final class ProductKey {

    private final long sellerId;
    private final long productId;

    public ProductKey(long sellerId, long productId) {
        this.sellerId = sellerId;
        this.productId = productId;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof ProductKey)) {  // null will already be checked here
            return false;
        }

        ProductKey other = (ProductKey) obj;

        return this.sellerId == other.sellerId
                && this.productId == other.productId;
    }

    @Override
    public int hashCode() {

        int result = Long.hashCode(productId);

        result = 31 * result
                + Long.hashCode(sellerId);

        return result;
    }
}
