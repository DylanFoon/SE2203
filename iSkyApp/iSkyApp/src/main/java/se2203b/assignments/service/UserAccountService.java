package se2203b.assignments.service;

import org.springframework.stereotype.Service;
import se2203b.assignments.domain.Role;
import se2203b.assignments.domain.UserAccount;
import se2203b.assignments.repo.UserAccountRepository;

import java.util.List;

@Service
public class UserAccountService {
    private final UserAccountRepository repo;

    public UserAccountService(UserAccountRepository repo) {
        this.repo = repo;
    }

    public boolean isInitialized() {
        List<UserAccount> users = repo.findByRole(Role.MASTER);
        return !users.isEmpty();
    }

    public int businessManagersCount() {
        return repo.findByRole(Role.BUSINESS_MANAGER).size();
    }

    public int networkAdministratorsCount() {
        return repo.findByRole(Role.NETWORK_ADMINISTRATOR).size();
    }

    public int lineOfBusinessesCount() {
        return repo.findByRole(Role.LINE_OF_BUSINESS_EXECUTIVE).size();
    }

    public void createMaster(String username, String rawPassword) {
        String u = username.trim().toLowerCase();
        if (repo.countByRole(Role.MASTER) > 0) {
            throw new IllegalStateException("Already initialized");
        }
        if (repo.countByUsername(u) > 0) {
            throw new IllegalStateException("Username exists");
        }
        String hash = PasswordUtil.hashPassword(rawPassword);
        UserAccount master = new UserAccount(u, Role.MASTER, hash, true);
        repo.save(master);
    }

    public UserAccount authenticate(String username, String rawPassword) {
        String u = username.trim().toLowerCase();
        UserAccount user = repo.findByUsername(u);
        if (user == null || !PasswordUtil.verify(rawPassword, user.getPasswordHash())) {
            return null;
        }
        return user;
    }

    public void changePassword(String username, String currentRawPassword, String newRawPassword) {
        String u = username.trim().toLowerCase();
        UserAccount user = repo.findByUsername(u);
        if (!PasswordUtil.verify(currentRawPassword, user.getPasswordHash())) {
            throw new IllegalArgumentException("Current password incorrect");
        }
        user.setPasswordHash(PasswordUtil.hashPassword(newRawPassword));
        user.setMustChangePassword(false);
        repo.save(user);
    }

    public void createUser(String username, String rawPassword, Role role) {
        String u = username.trim().toLowerCase();
        if (repo.countByUsername(u) > 0) {
            throw new IllegalStateException("Username exists");
        }
        String hash = PasswordUtil.hashPassword(rawPassword);
        UserAccount user = new UserAccount(u, role, hash, true);
        repo.save(user);
    }

    public boolean allRolesHaveAtLeastOneUser() {
        return repo.countByRole(Role.BUSINESS_MANAGER) > 0
                && repo.countByRole(Role.NETWORK_ADMINISTRATOR) > 0
                && repo.countByRole(Role.LINE_OF_BUSINESS_EXECUTIVE) > 0;
    }
}