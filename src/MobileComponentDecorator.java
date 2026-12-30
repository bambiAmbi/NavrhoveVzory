public abstract class MobileComponentDecorator implements MobileComponent {

    protected final MobileComponent wrapped;

    protected MobileComponentDecorator(MobileComponent wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public int getRam() {
        return wrapped.getRam();
    }

    @Override
    public String getDescription() {
        return wrapped.getDescription();
    }
}
