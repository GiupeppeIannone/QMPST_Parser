package ProgramType;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class programFreeVars implements ProgVisitor<Set<String>> {

    @Override
    public Set<String> visitBranching(Branching branching) {
        Set<String> tmp = new HashSet<>();
        for (String branchLabel : branching.branches.keySet()) {
            tmp.addAll(branching.branches.get(branchLabel).accept(this));
        }
        return tmp;
    }

    @Override
    public Set<String> visitCall(Call call) {
        Set<String> tmp = new HashSet<>();
        for (String varString : call.arguments) {
            tmp.add(varString);
        }
        return tmp;
    }

    @Override
    public Set<String> visitConditional(Conditional conditional) {
        Set<String> tmp = new HashSet<>();
        tmp.addAll(conditional.optionA.accept(this));
        tmp.addAll(conditional.optionB.accept(this));
        return tmp;
    }

    @Override
    public Set<String> visitDefinition(Definition definition) {
        Set<String> tmp = new HashSet<>();
        tmp.addAll(definition.proc.accept(this));
        tmp.removeAll(Arrays.asList(definition.classicalArguments));
        tmp.removeAll(Arrays.asList(definition.linearArguments));
        tmp.addAll(definition.prog.accept(this));
        return tmp;
    }

    @Override
    public Set<String> visitGeneration(Generation generation) {
        Set<String> tmp = new HashSet<>();
        tmp.addAll(generation.continuation.accept(this));
        tmp.remove(generation.variable);
        return tmp;
    }

    @Override
    public Set<String> visitInaction(Inaction inaction) {
        Set<String> tmp = new HashSet<>();
        for (String qvar : inaction.ownedqbits) {
            tmp.add(qvar);
        }
        return tmp;
    }

    @Override
    public Set<String> visitMeasurement(Measurement measurement) {
        Set<String> tmp = new HashSet<>();
        tmp.addAll(Arrays.asList(measurement.measuredVars));
        tmp.addAll(measurement.continuation.accept(this));
        tmp.remove(measurement.variable);
        return tmp;
    }

    @Override
    public Set<String> visitProgBranch(ProgBranch progBranch) {
        Set<String> tmp = new HashSet<>();
        tmp.addAll(progBranch.continuation.accept(this));
        tmp.removeAll(Arrays.asList(progBranch.vars));
        return tmp;
    }

    @Override
    public Set<String> visitSelection(Selection selection) {
        Set<String> tmp = new HashSet<>();
        if (selection.expression.length == 1 && selection.expression[0] != "unit") {
            tmp.add(selection.expression[0]);
        }
        tmp.addAll(selection.continuation.accept(this));
        return tmp;
    }

    @Override
    public Set<String> visitUnitOp(UnitOp unitOp) {
        Set<String> tmp = new HashSet<>();
        for (String qvar : unitOp.vars) {
            tmp.add(qvar);
        }
        tmp.addAll(unitOp.continuation.accept(this));
        return tmp;
    }

}
