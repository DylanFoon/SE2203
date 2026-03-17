package Lab6.Exercise3.Service;

import Lab6.Exercise3.domain.Contact;
import Lab6.Exercise3.repo.ContactRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactService {

    private final ContactRepository contactRepository;

    public ContactService(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    public List<Contact> findAll() {
        return contactRepository.findAll();
    }

    public Contact save(Contact contact) {
        return contactRepository.save(contact);
    }

    public void delete(Contact contact) {
        if (contact != null && contact.getId() != null) {
            contactRepository.delete(contact);
        }
    }
}