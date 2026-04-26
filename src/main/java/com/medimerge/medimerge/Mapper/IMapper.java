package com.medimerge.medimerge.Mapper;

public interface IMapper<Tinput,TOutput > {
    public TOutput Map(Tinput input);
}
