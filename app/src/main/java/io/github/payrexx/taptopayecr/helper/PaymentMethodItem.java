package io.github.payrexx.taptopayecr.helper;

import io.github.payrexx.taptopay.sdk.model.transaction.PaymentMethod;

public class PaymentMethodItem {
    private final PaymentMethod value;
    private final String name;
    public PaymentMethodItem(PaymentMethod value, String name) {
        this.value = value;
        this.name = name;
    }

    @Override
    public String toString() {
        return this.name;
    }

    public PaymentMethod getValue() {
        return this.value;
    }

}
