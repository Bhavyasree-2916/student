package org.example.student.service;

import org.example.student.entity.SEntity;
import org.example.student.repo.SRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SService {

    @Autowired
    private SRepo repo;

    public SEntity storeData(SEntity s)
    {
        if(s.getAge()>0)
        {
            return repo.save(s);
        }
        return null;
    }

    public List<SEntity> getAll()
    {
        return repo.findAll();
    }

    public SEntity getRoll(int rollno)
    {
        return repo.findByRollno(rollno);
    }
}
