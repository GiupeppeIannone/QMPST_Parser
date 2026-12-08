package ProgramType;

public interface VisitableProg {
    <T> T accept(ProgVisitor<T> visitor);
}
