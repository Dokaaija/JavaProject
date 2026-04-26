package com.medimerge.medimerge.PipeAndFilters;

import com.medimerge.medimerge.DSL.DependencyEngine;
import com.medimerge.medimerge.DSL.RuleProcess;
import com.medimerge.medimerge.model.entity.MedicalResult;
import com.medimerge.medimerge.model.entity.ResultStatus;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class RuleFilter<TRequest> implements IFilter<TRequest> {

    private final List<RuleProcess<MedicalResult, MedicalContext<TRequest>>> rules;

    public RuleFilter() {
        this.rules = List.of(
                DependencyEngine.<MedicalResult, MedicalContext<TRequest>>forRule()
                        .ifCondition((result, context) ->
                                "GLUCOSE".equals(result.getTestCode())
                                        && result.getValue().compareTo(BigDecimal.valueOf(70)) < 0)
                        .then((result, context) ->
                                result.setStatus(ResultStatus.ABNORMAL)),

                DependencyEngine.<MedicalResult, MedicalContext<TRequest>>forRule()
                        .ifCondition((result, context) ->
                                "GLUCOSE".equals(result.getTestCode())
                                        && result.getValue().compareTo(BigDecimal.valueOf(70)) >= 0
                                        && result.getValue().compareTo(BigDecimal.valueOf(99)) <= 0)
                        .then((result, context) ->
                                result.setStatus(ResultStatus.NORMAL)),

                DependencyEngine.<MedicalResult, MedicalContext<TRequest>>forRule()
                        .ifCondition((result, context) ->
                                "GLUCOSE".equals(result.getTestCode())
                                        && result.getValue().compareTo(BigDecimal.valueOf(99)) > 0
                                        && result.getValue().compareTo(BigDecimal.valueOf(125)) <= 0)
                        .then((result, context) ->
                                result.setStatus(ResultStatus.ABNORMAL)),

                DependencyEngine.<MedicalResult, MedicalContext<TRequest>>forRule()
                        .ifCondition((result, context) ->
                                "GLUCOSE".equals(result.getTestCode())
                                        && result.getValue().compareTo(BigDecimal.valueOf(125)) > 0)
                        .then((result, context) ->
                                result.setStatus(ResultStatus.CRITICAL))
        );
    }

    @Override
    public MedicalContext<TRequest> execute(MedicalContext<TRequest> context) {
        if (context.getMedicalResult() == null) {
            throw new IllegalArgumentException("MedicalResult nie został utworzony przed RuleFilter.");
        }

        for (RuleProcess<MedicalResult, MedicalContext<TRequest>> rule : rules) {
            rule.execute(context.getMedicalResult(), context);
        }

        return context;
    }
}