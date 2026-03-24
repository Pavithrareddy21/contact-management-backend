package com.pavithra.contacts.controller;

import com.pavithra.contacts.entity.Contact;
import com.pavithra.contacts.service.ContactService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contacts")
@RequiredArgsConstructor
@CrossOrigin("*")
public class ContactController {

    private final ContactService service;

    @PostMapping
    public Contact create(@Valid @RequestBody Contact contact) {
        return service.createContact(contact);
    }

    @GetMapping
    public List<Contact> getAll() {
        return service.getAllContacts();
    }

    @GetMapping("/{id}")
    public Contact getById(@PathVariable Long id) {
        return service.getContactById(id);
    }

    @PutMapping("/{id}")
    public Contact update(@PathVariable Long id, @Valid @RequestBody Contact contact) {
        return service.updateContact(id, contact);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteContact(id);
        return "Deleted successfully";
    }

    @GetMapping("/search")
    public List<Contact> search(@RequestParam String query) {
        return service.searchContacts(query);
    }
}