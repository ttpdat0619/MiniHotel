package lab.gods.minihotel.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lab.gods.minihotel.entity.*;
import lab.gods.minihotel.helper.LogHelper;
import lab.gods.minihotel.repository.RoleRepository;
import lab.gods.minihotel.repository.UserProfileRepository;
import lab.gods.minihotel.repository.UserRepository;
import lab.gods.minihotel.util.JwtUtils;

@Service
public class AuthService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private UserProfileRepository userProfileRepository;

    @Autowired
    LogHelper logHelper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtils jwrUtils;

    public String login(String identity, String rawPassword) {

        User user = userRepository.findByUsername(identity)
                .orElseGet(() -> userRepository.findByPhoneNumber(identity)
                        .orElseThrow(() -> new RuntimeException("User not found")));

        if (passwordEncoder.matches(rawPassword, user.getPasswordHash())) {
            String token = jwrUtils.generateToken(user);

            return token;
        }

        throw new RuntimeException("Invalid Password");
    }

    @Transactional
    public User registerCustomer(String phone, String rawPassword, String firstName, String lastName, String email,
            String personalId, String address) {

        if (userRepository.findByPhoneNumber(phone).isPresent()) {
            throw new RuntimeException("Phone Number already exists");
        }

        // Create new user
        User user = new User();
        user.setUserID(logHelper.generateUUIDv7()); // Create ID from Log Helper
        user.setPhoneNumber(phone);
        user.setPasswordHash(passwordEncoder.encode(rawPassword));

        Role customerRole = roleRepository.findByRoleName("Customer")
                .orElseThrow(() -> new RuntimeException("Role Customer not found"));
        user.setRole(customerRole);
        user.setActive(true);
        User saveUser = userRepository.save(user);

        // Create Userprofile
        UserProfile profile = new UserProfile();
        profile.setPersonalID(logHelper.generateUUIDv7());
        profile.setUser(saveUser);
        profile.setFirstName(firstName);
        profile.setLastName(lastName);
        profile.setEmail(email);
        profile.setPersonalID(personalId);
        profile.setAddress(address);
        userProfileRepository.save(profile);

        // Write log
        logHelper.saveLog(
                saveUser,
                "Register Customer & Profile",
                "Users",
                saveUser.getUserID(),
                phone);

        return saveUser;
    }
}
