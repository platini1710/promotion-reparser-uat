package com.falabella.spf.map;

import java.util.List;

public class SPFPaymentTypeWrapper {

    private List<String> paymentTypeList;
    private List<String> subPaymentTypeList;

    public SPFPaymentTypeWrapper(List<String> paymentTypeList, List<String> subPaymentTypeList) {
        this.paymentTypeList = paymentTypeList;
        this.subPaymentTypeList = subPaymentTypeList;
    }

    public List<String> getPaymentTypeList() {
        return paymentTypeList;
    }

    public void setPaymentTypeList(List<String> paymentTypeList) {
        this.paymentTypeList = paymentTypeList;
    }

    public List<String> getSubPaymentTypeList() {
        return subPaymentTypeList;
    }

    public void setSubPaymentTypeList(List<String> subPaymentTypeList) {
        this.subPaymentTypeList = subPaymentTypeList;
    }
}
