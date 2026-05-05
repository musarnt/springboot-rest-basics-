package com.riwi.demo.repositories;

import com.riwi.demo.models.Coder;
import java.util.List;

public interface ICoderRepository {

        List<Coder> findAll();
        void save(Coder coder);
        Coder findById(String id);
        void delete(Coder coder);

}