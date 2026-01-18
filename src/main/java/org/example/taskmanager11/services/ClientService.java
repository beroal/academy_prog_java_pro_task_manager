package org.example.taskmanager11.services;

import org.example.taskmanager11.repo.ClientRepository;
import org.example.taskmanager11.model.Client;
import org.example.taskmanager11.utils.Utils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ClientService {

    private final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @Transactional
    public void addClient(String login, String password) {
        if (clientRepository.findByLogin(login) != null) {
            throw new RuntimeException("Client already exists: " + login);
        }

        String salt = Utils.generateRandomString(10);
        clientRepository.save(new Client(login, salt, Utils.passwordHash(salt, password)));
    }

    @Transactional
    public void changePassword(String login, String password) {
        Client client = clientRepository.findByLogin(login);
        if (client == null) {
            throw new RuntimeException("No client: " + login);
        }

        String salt = Utils.generateRandomString(10);
        client.setSalt(salt);
        client.setPassword(Utils.passwordHash(salt, password));
    }

    @Transactional(readOnly = true)
    public boolean checkClient(String login, String password) {
        Client client = clientRepository.findByLogin(login);
        if (client == null) {
            return false;
        }

        String hash = Utils.passwordHash(client.getSalt(), password);
        return hash.equals(client.getPassword());
    }

}
