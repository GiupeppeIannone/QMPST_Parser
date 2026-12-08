package ProgramType;

public abstract class ProgramType implements VisitableProg {

    @Override
    public abstract <T> T accept(ProgVisitor<T> visitor);

}
