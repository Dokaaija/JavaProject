package com.medimerge.medimerge.PipeAndFilters;

import com.medimerge.medimerge.Mapper.IMapper;
import com.medimerge.medimerge.model.entity.MedicalResult;

public class MapperFilter<TRequest> implements IFilter<TRequest> {

    private final IMapper<TRequest, MedicalResult> mapper;

    public MapperFilter(IMapper<TRequest, MedicalResult> mapper) {
        this.mapper = mapper;
    }

    @Override
    public MedicalContext<TRequest> execute(MedicalContext<TRequest> context) {
        MedicalResult medicalResult = mapper.Map(context.getRequest());

        context.setMedicalResult(medicalResult);

        return context;
    }
}