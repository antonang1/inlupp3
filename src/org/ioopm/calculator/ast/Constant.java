package org.ioopm.calculator.ast;

public class Constant extends Atom {
    final double value;

    public Constant(double value) {
        this.value = value;
    }

    @Override
    public boolean isConstant() {
        return true;
    }

    @Override
    public double getValue() {
        return this.value;
    }

    @Override
    public int hashCode() {
        return Double.hashCode(this.value + 0.0); // +0.0 för att undvika -0.0 och 0.0 som olika hashkoder
    }

    @Override // för att equals() finns redan i superklassen Object.
    public boolean equals(Object other) {
        if (other instanceof Constant) {
            return this.equals((Constant) other);
        } else {
            return false;
        }
    }

    public boolean equals(Constant other) {
        return this.value == other.value;
    }

    public String toString() {
        return String.valueOf(this.value);
    }

    public SymbolicExpression eval(Environment vars) {
        return this;
    }
}
