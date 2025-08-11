package com.Ecommerce.services.auth;


import com.Ecommerce.dto.SignupRequest;
import com.Ecommerce.dto.UserDto;
import com.Ecommerce.entity.Users;
import com.Ecommerce.enums.UserRole;
import com.Ecommerce.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {
    
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;


    public UserDto createUser(SignupRequest signupRequest){

        Users users = new Users();

        users.setEmail(signupRequest.getEmail());
        users.setName(signupRequest.getName());
        users.setPassword(new BCryptPasswordEncoder().encode(signupRequest.getPassword()));
        users.setRole(UserRole.CUSTOMER);
        Users createdUser = userRepository.save(users);

        UserDto userDto = new UserDto();
        userDto.setId(createdUser.getId());

        return userDto;

    }

    public Boolean hasUserWithEmail(String email){
        return  userRepository.findFirstByEmail(email).isPresent();
    }


    @PostConstruct
    public Users createAdminAccount(){

        Users adminAccount = userRepository.findByRole(UserRole.ADMIN);
        if(adminAccount == null){
            Users newUser = new Users();

            newUser.setEmail("admin@test.com");
            newUser.setName("admin");
            newUser.setRole(UserRole.ADMIN);
            newUser.setPassword(new BCryptPasswordEncoder().encode("admin"));
            return userRepository.save(newUser);
        }
        return adminAccount;
    }


}
