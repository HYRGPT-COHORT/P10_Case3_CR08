package com.deloitte.service.impl;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.deloitte.dao.UserDAO;
import com.deloitte.exception.UserAlreadyExistsException;
import com.deloitte.model.User;
import com.deloitte.service.UserService;
import com.deloitte.util.AppConstants;
import com.deloitte.util.PasswordUtil;

/**
 * UserServiceImpl - Business logic for user registration and authentication.
 *
 * Uses constructor injection for loose coupling (no @Autowired on field).
 * Throws typed exceptions instead of returning null, enabling
 * GlobalExceptionHandler to provide consistent error responses.
 */
@Service
public class UserServiceImpl implements UserService {

    private static final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

    private final UserDAO userDAO;

    public UserServiceImpl(UserDAO userDAO) {
        this.userDAO = userDAO;
    }

    /**
     * Registers a new user with a hashed password.
     * Throws UserAlreadyExistsException if the email is already taken.
     *
     * @param email    the user's email address (must be unique)
     * @param password plaintext password (will be hashed before storage)
     * @param role     ROLE_USER or ROLE_ADMIN (see AppConstants)
     * @return the newly created User with generated ID
     */
    @Override
    
    public User register(String email, String password, String role) {
        logger.info("Registration attempt for email: {}", email);

        // Reject duplicate emails
        if (userDAO.existsByEmail(email)) {
            logger.warn("Registration failed - email already exists: {}", email);
            throw new UserAlreadyExistsException(email);
        }

        // Hash password before persisting
        String hashedPassword = PasswordUtil.hashPassword(password);

        User user = new User();
        user.setEmail(email);
        user.setPassword(hashedPassword);
        user.setRole(role);

        Long userId = userDAO.save(user);
        user.setUserId(userId);

        logger.info("User registered successfully with ID: {}", userId);
        return user;
    }

    /**
     * Authenticates a user by verifying email and BCrypt password hash.
     *
     * @param email    the user's email address
     * @param password plaintext password to verify
     * @return Optional containing the User if credentials are valid, empty otherwise
     */
    @Override
    public Optional<User> authenticate(String email, String password) {
        logger.debug("Authentication attempt for email: {}", email);

        Optional<User> userOpt = userDAO.findByEmail(email);

        if (!userOpt.isPresent()) {
            logger.warn("Authentication failed - user not found: {}", email);
            return Optional.empty();
        }

        User user = userOpt.get();
        boolean passwordMatch = PasswordUtil.verifyPassword(password, user.getPassword());

        if (passwordMatch) {
            logger.info("Authentication successful for user ID: {}", user.getUserId());
            return Optional.of(user);
        }

        logger.warn("Authentication failed - wrong password for email: {}", email);
        return Optional.empty();
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return userDAO.findByEmail(email);
    }

    @Override
    public Optional<User> findById(Long userId) {
        return userDAO.findById(userId);
    }

    @Override
    public boolean emailExists(String email) {
        return userDAO.existsByEmail(email);
    }

	@Override
	public List<User> findAll() {
		// TODO Auto-generated method stub
		return userDAO.findAll();
	}
}