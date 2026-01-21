package datamodel;

public final class CalculatorImpl implements Calculator {

    private static final CalculatorImpl INSTANCE = new CalculatorImpl();

    private CalculatorImpl() {}

    public static Calculator getInstance() {
        return INSTANCE;
    }

    @Override
    public long includedVAT(long gross, double rate) {

        if (gross <= 0 || rate <= 0) return 0L;

        double vat = gross * (rate / (1.0 + rate));

        if (vat < 0) return 0L;

        if (vat > Long.MAX_VALUE) return Long.MAX_VALUE;

        return Math.round(vat);
    }
}
