package com.pavithra.contacts.service;

import com.pavithra.contacts.entity.Contact;
import com.pavithra.contacts.exception.ResourceNotFoundException;
import com.pavithra.contacts.repository.ContactRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ContactServiceImpl implements ContactService {

    private final ContactRepository repository;

    @Override
    public Contact createContact(Contact contact) {

        // Edge case: duplicate primary number
        repository.findByPrimaryContactNumber(contact.getPrimaryContactNumber())
                .ifPresent(c -> {
                    throw new RuntimeException("Primary contact number already exists");
                });

        return repository.save(contact);
    }

    @Override
    public List<Contact> getAllContacts() {
        return repository.findAll();
    }

    @Override
    public Contact getContactById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contact not found with id: " + id));
    }

    @Override
    public Contact updateContact(Long id, Contact updated) {

        Contact existing = getContactById(id);

        // Edge case: duplicate number during update
        repository.findByPrimaryContactNumber(updated.getPrimaryContactNumber())
                .ifPresent(c -> {
                    if (!c.getId().equals(id)) {
                        throw new RuntimeException("Primary number already used by another contact");
                    }
                });

        existing.setFirstName(updated.getFirstName());
        existing.setLastName(updated.getLastName());
        existing.setPrimaryContactNumber(updated.getPrimaryContactNumber());
        existing.setSecondaryContactNumber(updated.getSecondaryContactNumber());
        existing.setBirthDate(updated.getBirthDate());

        return repository.save(existing);
    }

    @Override
    public void deleteContact(Long id) {
        Contact contact = getContactById(id);
        repository.delete(contact);
    }

    @Override
    public List<Contact> searchContacts(String query) {
        return repository.findByFirstNameContainingIgnoreCase(query);
    }
}