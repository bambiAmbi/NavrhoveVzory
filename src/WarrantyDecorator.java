public final class WarrantyDecorator extends MobileComponentDecorator {

    private final int years;

    public WarrantyDecorator(MobileComponent wrapped, int years) {
        super(wrapped);
        this.years = years;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + záruka " + years + " roky";
    }
}
