// package com.legal.controller;

// import com.legal.model.Case;
// import com.legal.service.CaseService;
// import org.springframework.web.bind.annotation.*;

// import java.util.List;

// @RestController
// @RequestMapping("/cases")
// @CrossOrigin("*")
// public class CaseController {

//     private final CaseService service;

//     public CaseController(CaseService service) {
//         this.service = service;
//     }

//     @PostMapping
//     public Case create(@RequestBody Case c) {
//         return service.createCase(c);
//     }

//     @GetMapping
//     public List<Case> getAll() {
//         return service.getAllCases();
//     }

//     @PutMapping("/{id}")
//     public Case update(@PathVariable Long id, @RequestBody Case c) {
//         return service.updateCase(id, c);
//     }

//     @DeleteMapping("/{id}")
//     public void delete(@PathVariable Long id) {
//         service.deleteCase(id);
//     }
// }

package com.legal.controller;

import com.legal.model.Case;
import com.legal.service.CaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cases")
public class CaseController {

    @Autowired
    private CaseService service;

    @PostMapping
    public Case addCase(@RequestBody Case c) {
        return service.saveCase(c);
    }

    @GetMapping
    public List<Case> getAllCases() {
        return service.getAllCases();
    }
}