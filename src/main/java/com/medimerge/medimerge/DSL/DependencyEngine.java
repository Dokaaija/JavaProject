package com.medimerge.medimerge.DSL;

public final class DependencyEngine {

    private DependencyEngine() {
    }

    public static <TLeft, TRight> RuleProcess<TLeft, TRight> forRule() {
        return new RuleProcess<>();
    }
}