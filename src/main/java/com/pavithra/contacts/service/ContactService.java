package com.pavithra.contacts.service;

import com.pavithra.contacts.entity.Contact;

import java.util.List;

public interface ContactService {

    Contact createContact(Contact contact);

    List<Contact> getAllContacts();

    Contact getContactById(Long id);

    Contact updateContact(Long id, Contact contact);

    void deleteContact(Long id);

    List<Contact> searchContacts(String query);
}