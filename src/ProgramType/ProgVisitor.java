package ProgramType;

public interface ProgVisitor<T> {
    T visitSelection(Selection selection);

    T visitBranching(Branching branching);

    T visitInaction(Inaction inaction);

    T visitMeasurement(Measurement measurement);

    T visitUnitOp(UnitOp unitOp);

    T visitGeneration(Generation generation);

    T visitDefinition(Definition definition);

    T visitCall(Call call);

    T visitConditional(Conditional conditional);

    T visitProgBranch(ProgBranch progBranch);
}
