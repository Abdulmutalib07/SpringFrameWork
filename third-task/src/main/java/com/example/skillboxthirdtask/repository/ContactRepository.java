package com.example.skillboxthirdtask.repository;

import com.example.skillboxthirdtask.entity.Contact;

import java.util.List;
import java.util.Optional;

public interface ContactRepository {

    List<Contact> findAll();

    Optional<Contact> findById(Long id);

    Contact insert(Contact contact);

    Contact update(Contact contact);

    void deleteById(Long id);
}
