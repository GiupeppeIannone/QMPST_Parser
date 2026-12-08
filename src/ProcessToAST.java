import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import LocalType.LocalType;
import ProgramType.*;

public class ProcessToAST extends ProgramBaseVisitor<ProgramType> {

    @Override
    public ProgramType visitQbGeneration(ProgramParser.QbGenerationContext ctx) {
        String variable = ctx.VAR().getText();
        ProgramType cont = this.visit(ctx.process());
        Generation retValue = new Generation(variable, cont);
        return retValue;
    }

    @Override
    public ProgramType visitBranching(ProgramParser.BranchingContext ctx) {
        programBranchVisitor visitor = new programBranchVisitor();
        String participant = ctx.participant().getText();
        Map<String, ProgBranch> branchesList = visitor.visit(ctx.branch());
        Branching ret = new Branching(participant, branchesList);
        return ret;
    }

    @Override
    public ProgramType visitCall(ProgramParser.CallContext ctx) {
        String procName = ctx.PROCNAME().getText();
        int i = ctx.expression().size();
        String[] arguments = new String[i];
        for (int j = 0; j < i; j++) {
            arguments[j] = ctx.expression(j).getText();
        }
        Call ret = new Call(procName, arguments);
        return ret;
    }

    @Override
    public ProgramType visitConditional(ProgramParser.ConditionalContext ctx) {
        String expression = ctx.expression().getText();
        ProgramType option1 = this.visit(ctx.process(0));
        ProgramType option2 = this.visit(ctx.process(1));
        Conditional ret = new Conditional(expression, option1, option2);
        return ret;
    }

    @Override
    public ProgramType visitControlledNot(ProgramParser.ControlledNotContext ctx) {
        String opType = "CNot";
        String[] vars = new String[2];
        vars[0] = ctx.VAR(0).getText();
        vars[1] = ctx.VAR(1).getText();
        ProgramType cont = this.visit(ctx.process());
        UnitOp ret = new UnitOp(opType, vars, cont);
        return ret;
    }

    @Override
    public ProgramType visitDefinition(ProgramParser.DefinitionContext ctx) {
        String procName = ctx.PROCNAME().getText();
        /*
         * int i = ctx.VAR().size();
         * String[] parameters = new String[i];
         * for (int j = 0; j < i; j++) {
         * parameters[j] = ctx.VAR(j).getText();
         * }
         */
        String[] classicalParameters = new String[0];
        String[] linearParameters = new String[0];
        if (ctx.firstList != null) {
            List<String> tmp = new ArrayList<>();
            for (int i = 0; i < ctx.firstList.VAR().size(); i++) {
                tmp.add(ctx.firstList.VAR(i).getText());
            }
            classicalParameters = tmp.toArray(new String[0]);
        }
        if (ctx.qbitList != null) {
            List<String> tmp = new ArrayList<>();
            for (int i = 0; i < ctx.qbitList.VAR().size(); i++) {
                tmp.add(ctx.qbitList.VAR(i).getText());
            }
            linearParameters = tmp.toArray(new String[0]);
        }

        ProgramType proc = this.visit(ctx.process(0));
        ProgramType prog = this.visit(ctx.process(1));
        expectedLocalTypeVisitor visitor = new expectedLocalTypeVisitor();
        LocalType expLocalType = visitor.visit(ctx.local());
        Definition ret = new Definition(procName, classicalParameters, linearParameters, proc, prog, expLocalType);
        return ret;
    }

    @Override
    public ProgramType visitHadamar(ProgramParser.HadamarContext ctx) {
        String opType = "H";
        String[] var = new String[1];
        var[0] = ctx.VAR().getText();
        ProgramType cont = this.visit(ctx.process());
        UnitOp ret = new UnitOp(opType, var, cont);
        return ret;
    }

    @Override
    public ProgramType visitInaction(ProgramParser.InactionContext ctx) {
        int i = ctx.VAR().size();
        String[] vars = new String[i];
        for (int j = 0; j < i; j++) {
            // probabilmente necessario controllo della presenza di: "-q-" nei token
            vars[j] = ctx.VAR(j).getText();
        }
        Inaction ret = new Inaction(vars);
        return ret;
    }

    @Override
    public ProgramType visitMeasurement(ProgramParser.MeasurementContext ctx) {
        String resVar = ctx.VAR(0).getText();
        int i = ctx.VAR().size() - 1;
        String[] measVars = new String[i];
        for (int j = 0; j < i; j++) {
            measVars[j] = ctx.VAR(j + 1).getText();
        }
        ProgramType continuation = this.visit(ctx.process());
        Measurement ret = new Measurement(resVar, measVars, continuation);
        return ret;
    }

    @Override
    public ProgramType visitPauliTransformation(ProgramParser.PauliTransformationContext ctx) {
        String opType = null;
        if (ctx.pauli.getText().matches("[0-3]")) {
            opType = "σ_{" + ctx.pauli.getText() + "}";
        } else System.err.println("Errore nella funzione di Pauli: numero di funzione errato");
        String[] var = new String[1];
        var[0] = ctx.VAR().getText();
        ProgramType cont = this.visit(ctx.process());
        UnitOp ret = new UnitOp(opType, var, cont);
        return ret;
    }

    @Override
    public ProgramType visitSelection(ProgramParser.SelectionContext ctx) {
        String participantString = ctx.participant().getText();
        String labelString = ctx.label() != null ? ctx.label().getText() : null;
        String[] expressionArray = null;
        if (ctx.expression() != null) {
            int i = ctx.expression().size();
            expressionArray = new String[i];
            for (int j = 0; j < i; j++) {
                expressionArray[j] = ctx.expression(j).getText();
            }
        } else {
            expressionArray = new String[1];
            expressionArray[0] = "unit";
        }

        ProgramType cont = this.visit(ctx.process());
        Selection ret = new Selection(participantString, labelString, expressionArray, cont);
        return ret;
    }

    @Override
    public ProgramType visitUnitaryOp(ProgramParser.UnitaryOpContext ctx) {
        return this.visit(ctx.unitop());
    }

}
