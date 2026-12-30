public final class InsuranceDecorator extends MobileComponentDecorator {

    private final String coverage;

    public InsuranceDecorator(MobileComponent wrapped, String coverage) {
        super(wrapped);
        this.coverage = coverage;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + pojištění (" + coverage + ")";
    }
}
