package com.falabella.spf.map;

import java.util.ArrayList;
import java.util.List;

public class PaymentMappingHelper {

    public static SPFPaymentTypeWrapper mapPaymentType(List<String> paymentOptionValue, List<String> paymentIssuerName, String seller) {
        if ("SOPE".equalsIgnoreCase(seller))
            return mapPaymentTypeSoPe(paymentOptionValue, paymentIssuerName);
        if ("SOCL".equalsIgnoreCase(seller))
            return mapPaymentTypeSoCl(paymentOptionValue, paymentIssuerName);
        if ("FACL".equalsIgnoreCase(seller))
            return mapPaymentTypeFaCl(paymentOptionValue, paymentIssuerName);
        if ("FAPE".equalsIgnoreCase(seller))
            return mapPaymentTypeFaCl(paymentOptionValue, paymentIssuerName);
        if ("FACO".equalsIgnoreCase(seller))
            return mapPaymentTypeFaCO(paymentOptionValue, paymentIssuerName);
        return null;
    }

    public static SPFPaymentTypeWrapper mapPaymentTypeSoPe(List<String> paymentOptionValue, List<String> paymentIssuerName) {
        List<String> spfPaymentTypeList = new ArrayList<String>();
        List<String> spfSubPaymentTypeList = new ArrayList<String>();
        SPFPaymentTypeWrapper spfPaymentTypeWrapper = new SPFPaymentTypeWrapper(spfPaymentTypeList, spfSubPaymentTypeList);

        if (paymentOptionValue.size() == 1 && paymentOptionValue.contains("WALLET")) {
            if (paymentIssuerName.size() == 1 && paymentIssuerName.contains("CMR_CREDIT_CARD"))
                spfPaymentTypeList.add("WC");
            else if (paymentIssuerName.size() == 1 && paymentIssuerName.contains("BANCO_FALABELLA_DEBIT_CARD"))
                spfPaymentTypeList.add("WC");
            else if (paymentIssuerName.size() == 2 && paymentIssuerName.contains("CMR_CREDIT_CARD") && paymentIssuerName.contains("BANCO_FALABELLA_DEBIT_CARD"))
                spfPaymentTypeList.add("WC");
            else if (paymentIssuerName.size() == 1 && paymentIssuerName.contains("EXTERNAL_DEBIT_CARD"))
                spfPaymentTypeList.add("WO");
            else if (paymentIssuerName.size() == 1 && paymentIssuerName.contains("EXTERNAL_CREDIT_CARD"))
                spfPaymentTypeList.add("WO");
            else if (paymentIssuerName.size() == 1 && paymentIssuerName.contains("SVA_WALLET"))
                spfPaymentTypeList.add("WO");
            else if (paymentIssuerName.size() == 3 && paymentIssuerName.contains("EXTERNAL_DEBIT_CARD") && paymentIssuerName.contains("EXTERNAL_CREDIT_CARD") && paymentIssuerName.contains("SVA_WALLET"))
                spfPaymentTypeList.add("WO");
            else if (paymentIssuerName.size() == 2 && paymentIssuerName.contains("CMR_CREDIT_CARD") && paymentIssuerName.contains("EXTERNAL_DEBIT_CARD")) {
                spfPaymentTypeList.add("WC");
                spfPaymentTypeList.add("WO");
            } else if (paymentIssuerName.size() == 2 && paymentIssuerName.contains("CMR_CREDIT_CARD") && paymentIssuerName.contains("EXTERNAL_CREDIT_CARD")) {
                spfPaymentTypeList.add("WC");
                spfPaymentTypeList.add("WO");
            } else if (paymentIssuerName.size() == 2 && paymentIssuerName.contains("CMR_CREDIT_CARD") && paymentIssuerName.contains("SVA_WALLET")) {
                spfPaymentTypeList.add("WC");
                spfPaymentTypeList.add("WO");
            } else if (paymentIssuerName.size() == 2 && paymentIssuerName.contains("BANCO_FALABELLA_DEBIT_CARD") && paymentIssuerName.contains("EXTERNAL_DEBIT_CARD")) {
                spfPaymentTypeList.add("WC");
                spfPaymentTypeList.add("WO");
            } else if (paymentIssuerName.size() == 2 && paymentIssuerName.contains("BANCO_FALABELLA_DEBIT_CARD") && paymentIssuerName.contains("EXTERNAL_CREDIT_CARD")) {
                spfPaymentTypeList.add("WC");
                spfPaymentTypeList.add("WO");
            } else if (paymentIssuerName.size() == 2 && paymentIssuerName.contains("BANCO_FALABELLA_DEBIT_CARD") && paymentIssuerName.contains("SVA_WALLET")) {
                spfPaymentTypeList.add("WC");
                spfPaymentTypeList.add("WO");
            } else if (paymentIssuerName.size() == 5 && paymentIssuerName.contains("CMR_CREDIT_CARD") && paymentIssuerName.contains("BANCO_FALABELLA_DEBIT_CARD")
                    && paymentIssuerName.contains("EXTERNAL_DEBIT_CARD") && paymentIssuerName.contains("EXTERNAL_CREDIT_CARD") && paymentIssuerName.contains("SVA_WALLET")) {
                spfPaymentTypeList.add("WC");
                spfPaymentTypeList.add("WO");
            }
        } else if (paymentOptionValue.size() == 1 && paymentOptionValue.contains("PINPAD_CARD")) {
            if (paymentIssuerName.size() == 1 && paymentIssuerName.contains("EXTERNAL_DEBIT_CARD"))
                spfPaymentTypeList.add("TD");
            else if (paymentIssuerName.size() == 1 && paymentIssuerName.contains("EXTERNAL_CREDIT_CARD"))
                spfPaymentTypeList.add("TD");
            else if (paymentIssuerName.size() == 1 && paymentIssuerName.contains("SVA_WALLET"))
                spfPaymentTypeList.add("TD");
            else if (paymentIssuerName.size() == 3 && paymentIssuerName.contains("EXTERNAL_DEBIT_CARD") && paymentIssuerName.contains("EXTERNAL_CREDIT_CARD") && paymentIssuerName.contains("SVA_WALLET"))
                spfPaymentTypeList.add("TD");
            else if (paymentIssuerName.size() == 1 && paymentIssuerName.contains("CMR_CREDIT_CARD"))
                spfPaymentTypeList.add("TF");
            else if (paymentIssuerName.size() == 1 && paymentIssuerName.contains("BANCO_FALABELLA_DEBIT_CARD"))
                spfPaymentTypeList.add("TF");
            else if (paymentIssuerName.size() == 2 && paymentIssuerName.contains("CMR_CREDIT_CARD") && paymentIssuerName.contains("BANCO_FALABELLA_DEBIT_CARD"))
                spfPaymentTypeList.add("TF");
            else if (paymentIssuerName.size() == 2 && paymentIssuerName.contains("CMR_CREDIT_CARD") && paymentIssuerName.contains("EXTERNAL_DEBIT_CARD")) {
                spfPaymentTypeList.add("TD");
                spfPaymentTypeList.add("TF");
            } else if (paymentIssuerName.size() == 2 && paymentIssuerName.contains("CMR_CREDIT_CARD") && paymentIssuerName.contains("EXTERNAL_CREDIT_CARD")) {
                spfPaymentTypeList.add("TD");
                spfPaymentTypeList.add("TF");
            } else if (paymentIssuerName.size() == 2 && paymentIssuerName.contains("CMR_CREDIT_CARD") && paymentIssuerName.contains("SVA_WALLET")) {
                spfPaymentTypeList.add("TD");
                spfPaymentTypeList.add("TF");
            } else if (paymentIssuerName.size() == 2 && paymentIssuerName.contains("BANCO_FALABELLA_DEBIT_CARD") && paymentIssuerName.contains("EXTERNAL_DEBIT_CARD")) {
                spfPaymentTypeList.add("TD");
                spfPaymentTypeList.add("TF");
            } else if (paymentIssuerName.size() == 2 && paymentIssuerName.contains("BANCO_FALABELLA_DEBIT_CARD") && paymentIssuerName.contains("EXTERNAL_CREDIT_CARD")) {
                spfPaymentTypeList.add("TD");
                spfPaymentTypeList.add("TF");
            } else if (paymentIssuerName.size() == 2 && paymentIssuerName.contains("BANCO_FALABELLA_DEBIT_CARD") && paymentIssuerName.contains("SVA_WALLET")) {
                spfPaymentTypeList.add("TD");
                spfPaymentTypeList.add("TF");
            } else if (paymentIssuerName.size() == 5 && paymentIssuerName.contains("CMR_CREDIT_CARD") && paymentIssuerName.contains("BANCO_FALABELLA_DEBIT_CARD")
                    && paymentIssuerName.contains("EXTERNAL_DEBIT_CARD") && paymentIssuerName.contains("EXTERNAL_CREDIT_CARD") && paymentIssuerName.contains("SVA_WALLET")) {
                spfPaymentTypeList.add("TD");
                spfPaymentTypeList.add("TF");
            }
        } else if (paymentOptionValue.size() == 2 && paymentOptionValue.contains("WALLET") && paymentOptionValue.contains("PINPAD_CARD")) {
            if (paymentIssuerName.size() == 1 && paymentIssuerName.contains("EXTERNAL_DEBIT_CARD")) {
                spfPaymentTypeList.add("TD");
                spfPaymentTypeList.add("WO");
            } else if (paymentIssuerName.size() == 1 && paymentIssuerName.contains("EXTERNAL_CREDIT_CARD")) {
                spfPaymentTypeList.add("TD");
                spfPaymentTypeList.add("WO");
            } else if (paymentIssuerName.size() == 1 && paymentIssuerName.contains("SVA_WALLET")) {
                spfPaymentTypeList.add("TD");
                spfPaymentTypeList.add("WO");
            } else if (paymentIssuerName.size() == 3 && paymentIssuerName.contains("EXTERNAL_DEBIT_CARD") && paymentIssuerName.contains("EXTERNAL_CREDIT_CARD") && paymentIssuerName.contains("SVA_WALLET")) {
                spfPaymentTypeList.add("TD");
                spfPaymentTypeList.add("WO");
            } else if (paymentIssuerName.size() == 1 && paymentIssuerName.contains("CMR_CREDIT_CARD")) {
                spfPaymentTypeList.add("TF");
                spfPaymentTypeList.add("WC");
            } else if (paymentIssuerName.size() == 1 && paymentIssuerName.contains("BANCO_FALABELLA_DEBIT_CARD")) {
                spfPaymentTypeList.add("TF");
                spfPaymentTypeList.add("WC");
            } else if (paymentIssuerName.size() == 2 && paymentIssuerName.contains("CMR_CREDIT_CARD") && paymentIssuerName.contains("BANCO_FALABELLA_DEBIT_CARD")) {
                spfPaymentTypeList.add("TF");
                spfPaymentTypeList.add("WC");
            } else if (paymentIssuerName.size() == 2 && paymentIssuerName.contains("CMR_CREDIT_CARD") && paymentIssuerName.contains("EXTERNAL_DEBIT_CARD")) {
                spfPaymentTypeList.add("TF");
                spfPaymentTypeList.add("TD");
                spfPaymentTypeList.add("WO");
                spfPaymentTypeList.add("WC");
            } else if (paymentIssuerName.size() == 2 && paymentIssuerName.contains("CMR_CREDIT_CARD") && paymentIssuerName.contains("EXTERNAL_CREDIT_CARD")) {
                spfPaymentTypeList.add("TF");
                spfPaymentTypeList.add("TD");
                spfPaymentTypeList.add("WO");
                spfPaymentTypeList.add("WC");
            } else if (paymentIssuerName.size() == 2 && paymentIssuerName.contains("CMR_CREDIT_CARD") && paymentIssuerName.contains("SVA_WALLET")) {
                spfPaymentTypeList.add("TF");
                spfPaymentTypeList.add("TD");
                spfPaymentTypeList.add("WO");
                spfPaymentTypeList.add("WC");
            } else if (paymentIssuerName.size() == 2 && paymentIssuerName.contains("BANCO_FALABELLA_DEBIT_CARD") && paymentIssuerName.contains("EXTERNAL_DEBIT_CARD")) {
                spfPaymentTypeList.add("TF");
                spfPaymentTypeList.add("TD");
                spfPaymentTypeList.add("WO");
                spfPaymentTypeList.add("WC");
            } else if (paymentIssuerName.size() == 2 && paymentIssuerName.contains("BANCO_FALABELLA_DEBIT_CARD") && paymentIssuerName.contains("EXTERNAL_CREDIT_CARD")) {
                spfPaymentTypeList.add("TF");
                spfPaymentTypeList.add("TD");
                spfPaymentTypeList.add("WO");
                spfPaymentTypeList.add("WC");
            } else if (paymentIssuerName.size() == 2 && paymentIssuerName.contains("BANCO_FALABELLA_DEBIT_CARD") && paymentIssuerName.contains("SVA_WALLET")) {
                spfPaymentTypeList.add("TF");
                spfPaymentTypeList.add("TD");
                spfPaymentTypeList.add("WO");
                spfPaymentTypeList.add("WC");
            } else if (paymentIssuerName.size() == 5 && paymentIssuerName.contains("CMR_CREDIT_CARD") && paymentIssuerName.contains("BANCO_FALABELLA_DEBIT_CARD")
                    && paymentIssuerName.contains("EXTERNAL_DEBIT_CARD") && paymentIssuerName.contains("EXTERNAL_CREDIT_CARD") && paymentIssuerName.contains("SVA_WALLET")) {
                spfPaymentTypeList.add("TF");
                spfPaymentTypeList.add("TD");
                spfPaymentTypeList.add("WO");
                spfPaymentTypeList.add("WC");
            }
        }

        return spfPaymentTypeWrapper;
    }

    public static SPFPaymentTypeWrapper mapPaymentTypeSoCl(List<String> paymentOptionValue, List<String> paymentIssuerName) {
        return mapPaymentTypeSoPe(paymentOptionValue, paymentIssuerName);
    }
    public static SPFPaymentTypeWrapper mapPaymentTypeFaCO(List<String> paymentOptionValue, List<String> paymentIssuerName) {
        List<String> spfPaymentTypeList = new ArrayList<String>();
        List<String> spfSubPaymentTypeList = new ArrayList<String>();
        SPFPaymentTypeWrapper spfPaymentTypeWrapper = new SPFPaymentTypeWrapper(spfPaymentTypeList, spfSubPaymentTypeList);

        if (paymentOptionValue.size() == 1 && paymentOptionValue.contains("WALLET")) {
            if (paymentIssuerName.size() == 1 && paymentIssuerName.contains("CMR_CREDIT_CARD")) {
                spfPaymentTypeList.add("22");
                spfSubPaymentTypeList.add("2");
            } else if (paymentIssuerName.size() == 1 && paymentIssuerName.contains("BANCO_FALABELLA_DEBIT_CARD")) {
                spfPaymentTypeList.add("22");
                spfSubPaymentTypeList.add("2");
            } else if (paymentIssuerName.size() == 2 && paymentIssuerName.contains("CMR_CREDIT_CARD") && paymentIssuerName.contains("BANCO_FALABELLA_DEBIT_CARD")) {
                spfPaymentTypeList.add("22");
                spfSubPaymentTypeList.add("2");
            } else if (paymentIssuerName.size() == 5 && paymentIssuerName.contains("CMR_CREDIT_CARD") && paymentIssuerName.contains("BANCO_FALABELLA_DEBIT_CARD")
                    && paymentIssuerName.contains("EXTERNAL_DEBIT_CARD") && paymentIssuerName.contains("EXTERNAL_CREDIT_CARD") && paymentIssuerName.contains("SVA_WALLET")) {
                spfPaymentTypeList.add("22");
            } else if (paymentIssuerName.size() == 1 && paymentIssuerName.contains("SVA_WALLET")) {
                spfPaymentTypeList.add("22");
                spfSubPaymentTypeList.add("1");
            } else if (paymentIssuerName.size() == 1 && paymentIssuerName.contains("EXTERNAL_DEBIT_CARD")) {
                spfPaymentTypeList.add("22");
                spfSubPaymentTypeList.add("3");
            } else if (paymentIssuerName.size() == 1 && paymentIssuerName.contains("EXTERNAL_CREDIT_CARD")) {
                spfPaymentTypeList.add("22");
                spfSubPaymentTypeList.add("3");
            } else if (paymentIssuerName.size() == 2 && paymentIssuerName.contains("EXTERNAL_DEBIT_CARD") && paymentIssuerName.contains("EXTERNAL_CREDIT_CARD")) {
                spfPaymentTypeList.add("22");
                spfSubPaymentTypeList.add("3");
            }
        } else if (paymentOptionValue.size() == 1 && paymentOptionValue.contains("PINPAD_CARD")) {
            if (paymentIssuerName.size() == 1 && paymentIssuerName.contains("CMR_CREDIT_CARD")) {
                spfPaymentTypeList.add("2");
            } else if (paymentIssuerName.size() == 1 && paymentIssuerName.contains("BANCO_FALABELLA_DEBIT_CARD")) {
                spfPaymentTypeList.add("2");
            } else if (paymentIssuerName.size() == 2 && paymentIssuerName.contains("CMR_CREDIT_CARD") && paymentIssuerName.contains("BANCO_FALABELLA_DEBIT_CARD")) {
                spfPaymentTypeList.add("2");
            }
        } else if (paymentOptionValue.size() == 2 && paymentOptionValue.contains("WALLET") && paymentOptionValue.contains("PINPAD_CARD")) {
            if (paymentIssuerName.size() == 1 && paymentIssuerName.contains("CMR_CREDIT_CARD")) {
                spfPaymentTypeList.add("2");
                spfPaymentTypeList.add("22");
                spfSubPaymentTypeList.add("2");
            } else if (paymentIssuerName.size() == 1 && paymentIssuerName.contains("BANCO_FALABELLA_DEBIT_CARD")) {
                spfPaymentTypeList.add("2");
                spfPaymentTypeList.add("22");
                spfSubPaymentTypeList.add("2");
            } else if (paymentIssuerName.size() == 2 && paymentIssuerName.contains("CMR_CREDIT_CARD") && paymentIssuerName.contains("BANCO_FALABELLA_DEBIT_CARD")) {
                spfPaymentTypeList.add("2");
                spfPaymentTypeList.add("22");
                spfSubPaymentTypeList.add("2");
            }
        }

        return spfPaymentTypeWrapper;
    }
    public static SPFPaymentTypeWrapper mapPaymentTypeFaCl(List<String> paymentOptionValue, List<String> paymentIssuerName) {
        List<String> spfPaymentTypeList = new ArrayList<String>();
        List<String> spfSubPaymentTypeList = new ArrayList<String>();
        SPFPaymentTypeWrapper spfPaymentTypeWrapper = new SPFPaymentTypeWrapper(spfPaymentTypeList, spfSubPaymentTypeList);

        if (paymentOptionValue.size() == 1 && paymentOptionValue.contains("WALLET")) {
            if (paymentIssuerName.size() == 1 && paymentIssuerName.contains("CMR_CREDIT_CARD")) {
                spfPaymentTypeList.add("22");
                spfSubPaymentTypeList.add("2");
            } else if (paymentIssuerName.size() == 1 && paymentIssuerName.contains("BANCO_FALABELLA_DEBIT_CARD")) {
                spfPaymentTypeList.add("22");
                spfSubPaymentTypeList.add("2");
            } else if (paymentIssuerName.size() == 2 && paymentIssuerName.contains("CMR_CREDIT_CARD") && paymentIssuerName.contains("BANCO_FALABELLA_DEBIT_CARD")) {
                spfPaymentTypeList.add("22");
                spfSubPaymentTypeList.add("2");
            } else if (paymentIssuerName.size() == 5 && paymentIssuerName.contains("CMR_CREDIT_CARD") && paymentIssuerName.contains("BANCO_FALABELLA_DEBIT_CARD")
                    && paymentIssuerName.contains("EXTERNAL_DEBIT_CARD") && paymentIssuerName.contains("EXTERNAL_CREDIT_CARD") && paymentIssuerName.contains("SVA_WALLET")) {
                spfPaymentTypeList.add("22");
            } else if (paymentIssuerName.size() == 1 && paymentIssuerName.contains("SVA_WALLET")) {
                spfPaymentTypeList.add("22");
                spfSubPaymentTypeList.add("1");
            } else if (paymentIssuerName.size() == 1 && paymentIssuerName.contains("EXTERNAL_DEBIT_CARD")) {
                spfPaymentTypeList.add("22");
                spfSubPaymentTypeList.add("3");
            } else if (paymentIssuerName.size() == 1 && paymentIssuerName.contains("EXTERNAL_CREDIT_CARD")) {
                spfPaymentTypeList.add("22");
                spfSubPaymentTypeList.add("3");
            } else if (paymentIssuerName.size() == 2 && paymentIssuerName.contains("EXTERNAL_DEBIT_CARD") && paymentIssuerName.contains("EXTERNAL_CREDIT_CARD")) {
                spfPaymentTypeList.add("22");
                spfSubPaymentTypeList.add("3");
            }
        } else if (paymentOptionValue.size() == 1 && paymentOptionValue.contains("PINPAD_CARD")) {
            if (paymentIssuerName.size() == 1 && paymentIssuerName.contains("CMR_CREDIT_CARD")) {
                spfPaymentTypeList.add("2");
            } else if (paymentIssuerName.size() == 1 && paymentIssuerName.contains("BANCO_FALABELLA_DEBIT_CARD")) {
                spfPaymentTypeList.add("2");
            } else if (paymentIssuerName.size() == 2 && paymentIssuerName.contains("CMR_CREDIT_CARD") && paymentIssuerName.contains("BANCO_FALABELLA_DEBIT_CARD")) {
                spfPaymentTypeList.add("2");
            }
        } else if (paymentOptionValue.size() == 2 && paymentOptionValue.contains("WALLET") && paymentOptionValue.contains("PINPAD_CARD")) {
            if (paymentIssuerName.size() == 1 && paymentIssuerName.contains("CMR_CREDIT_CARD")) {
                spfPaymentTypeList.add("2");
                spfPaymentTypeList.add("22");
                spfSubPaymentTypeList.add("2");
            } else if (paymentIssuerName.size() == 1 && paymentIssuerName.contains("BANCO_FALABELLA_DEBIT_CARD")) {
                spfPaymentTypeList.add("2");
                spfPaymentTypeList.add("22");
                spfSubPaymentTypeList.add("2");
            } else if (paymentIssuerName.size() == 2 && paymentIssuerName.contains("CMR_CREDIT_CARD") && paymentIssuerName.contains("BANCO_FALABELLA_DEBIT_CARD")) {
                spfPaymentTypeList.add("2");
                spfPaymentTypeList.add("22");
                spfSubPaymentTypeList.add("2");
            }
        }

        return spfPaymentTypeWrapper;
    }
}
