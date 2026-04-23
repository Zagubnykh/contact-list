package com.example.service;

import com.example.entity.Contact;
import com.example.repository.ContactRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ContactService {

    private final ContactRepository contactRepository;

    public List<Contact> getAllContacts() {
        return contactRepository.findAll();
    }

    public Contact getContactById(Long id) {
        return contactRepository.findById(id);
    }

    public void save(Contact contact) {
        if (contact.getId() == null) {
            contactRepository.save(contact);
        } else {
            contactRepository.update(contact);
        }
    }

    public void delete(Long id) {
        contactRepository.deleteById(id);
    }
}
