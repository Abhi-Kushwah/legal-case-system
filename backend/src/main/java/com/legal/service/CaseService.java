// package com.legal.service;

// import com.legal.model.Case;
// import com.legal.repository.CaseRepository;
// import org.springframework.stereotype.Service;

// import java.util.List;

// @Service
// public class CaseService {

//     private final CaseRepository repo;

//     public CaseService(CaseRepository repo) {
//         this.repo = repo;
//     }

//     public Case createCase(Case c) {
//         return repo.save(c);
//     }

//     public List<Case> getAllCases() {
//         return repo.findAll();
//     }

//     public Case updateCase(Long id, Case c) {
//         c.setId(id);
//         return repo.save(c);
//     }

//     public void deleteCase(Long id) {
//         repo.deleteById(id);
//     }
// }





















package com.legal.service;

import com.legal.model.Case;
import com.legal.repository.CaseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CaseService {

    @Autowired
    private CaseRepository repo;

    public Case saveCase(Case c) {
        return repo.save(c);
    }

    public List<Case> getAllCases() {
        return repo.findAll();
    }
}