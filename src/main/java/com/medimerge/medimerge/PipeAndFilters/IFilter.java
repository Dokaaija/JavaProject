package com.medimerge.medimerge.PipeAndFilters;

public interface IFilter<TRequest> {

    MedicalContext<TRequest> execute(MedicalContext<TRequest> context);
}
