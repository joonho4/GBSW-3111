package com.example.demo.service;

import com.example.demo.entity.Letter;
import com.example.demo.repository.LetterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class LetterService {
    private final LetterRepository letters;


    public Letter submit(Letter letter) { return letters.save(letter); }
    public List<Letter> findAll() { return letters.findAll(); }
    public Letter findById(Long id) { return letters.findById(id).orElseThrow(); }
    public void changeStatus(Long id, Letter.Status status) {
        Letter l = findById(id);
        l.setStatus(status);
    }
}