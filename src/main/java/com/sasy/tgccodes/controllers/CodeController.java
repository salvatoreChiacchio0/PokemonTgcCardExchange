package com.sasy.tgccodes.controllers;
import com.sasy.tgccodes.dto.Response;
import com.sasy.tgccodes.entities.Code;
import com.sasy.tgccodes.repositories.CodeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller // This means that this class is a Controller
@RequestMapping(path="/code")
public class CodeController {
    @Autowired
    private CodeRepository  codeRepository;


    @GetMapping("all")
    public Iterable<Code> code(){
        return codeRepository.findAll();
    }

    @PostMapping()
    public ResponseEntity<Response<Code>> createCode(@RequestBody Code newCode){
        if (codeRepository.existsByCode(newCode.getCode())) {
            throw new RuntimeException("Code already exists: " + newCode.getCode());
        }
        codeRepository.save(newCode);
        Response<Code> response = new Response<>("Ok", codeRepository.save(newCode));
        return new ResponseEntity<>(response, HttpStatus.OK);
    }


}
