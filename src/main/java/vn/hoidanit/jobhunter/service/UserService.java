package vn.hoidanit.jobhunter.service;

import org.springframework.stereotype.Service;
import vn.hoidanit.jobhunter.domain.User;
import vn.hoidanit.jobhunter.repository.UserRepository;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public User handleCreateUser(User user) {
        return this.userRepository.save(user);
    }

    public void handleDeleteUser(long id) {
        this.userRepository.deleteById(id);
    }

    public List<User> handleGetAllUsers() {
        return this.userRepository.findAll();
    }

    public User handleGetUserById(Long id){
        Optional<User> userOptional = this.userRepository.findById(id);
        if (userOptional.isPresent())
        {
            return userOptional.get();
        }
        return null;
    }

    public User handleUpdateUser(User reqUser){
        User currentUser = this.handleGetUserById(reqUser.getId());
        if (currentUser != null){
            currentUser.setName(reqUser.getName());
            currentUser.setEmail(reqUser.getEmail());
            currentUser.setPassword(reqUser.getPassword());
            //update
            currentUser = this.userRepository.save(currentUser);
        }
        return currentUser;
    }


    public User handleGetUserByUsername(String username){
        return this.userRepository.findUserByEmail(username);
    }
}
