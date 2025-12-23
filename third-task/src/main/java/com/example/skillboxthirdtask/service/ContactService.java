package com.example.skillboxthirdtask.service;

import com.example.skillboxthirdtask.entity.Contact;
import com.example.skillboxthirdtask.repository.ContactRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ContactService {

    private final ContactRepository contactRepository;

    public List<Contact> findAll() {
        return contactRepository.findAll();
    }

    public Optional<Contact> findById(Long id) {
        return contactRepository.findById(id);
    }

    public Contact save(Contact contact) {
        if (contact.getId() == null) {
            return contactRepository.insert(contact);
        } else {
            return contactRepository.update(contact);
        }
    }

    public void deleteById(Long id) {
        contactRepository.deleteById(id);
    }
}


