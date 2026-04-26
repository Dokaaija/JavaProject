package com.medimerge.medimerge.DSL;

import java.util.function.BiConsumer;
import java.util.function.BiPredicate;

public class RuleProcess<TModel, TContext> {

    private BiPredicate<TModel, TContext> condition;
    private BiConsumer<TModel, TContext> action;

    public RuleProcess<TModel, TContext> ifCondition(BiPredicate<TModel, TContext> condition) {
        this.condition = condition;
        return this;
    }

    public RuleProcess<TModel, TContext> then(BiConsumer<TModel, TContext> action) {
        this.action = action;
        return this;
    }

    public void execute(TModel model, TContext context) {
        if (condition.test(model, context)) {
            action.accept(model, context);
        }
    }
}
