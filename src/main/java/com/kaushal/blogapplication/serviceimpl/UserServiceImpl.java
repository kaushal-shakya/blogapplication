package com.kaushal.blogapplication.serviceimpl;

import com.kaushal.blogapplication.DTO.UserDTO;
import com.kaushal.blogapplication.entities.User;
import com.kaushal.blogapplication.exceptions.ResourceNotFoundException;
import com.kaushal.blogapplication.repositories.UserRepository;
import com.kaushal.blogapplication.services.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private final ModelMapper modelMapper;
    private final UserRepository userRepository;

    public UserServiceImpl(ModelMapper mapper, UserRepository userRepository) {
        modelMapper = mapper;
        this.userRepository = userRepository;
    }

    @Override
    public UserDTO createUser(UserDTO userDTO) {
        User user = modelMapper.map(userDTO, User.class);
        user.setCreatedOn(LocalDateTime.now().truncatedTo(ChronoUnit.MILLIS));
        user.setModifiedOn(LocalDateTime.now().truncatedTo(ChronoUnit.MILLIS));
        User addedUser = userRepository.save(user);
        return modelMapper.map(addedUser, UserDTO.class);
    }

    @Override
    public UserDTO updateUser(UserDTO userDTO, Long userId) {

        User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User" , "User Id" ,userId));
        user.setName(userDTO.getName());
        user.setEmail(userDTO.getEmail());
        user.setGender(userDTO.getGender());
        user.setAge(userDTO.getAge());
        user.setPassword(userDTO.getPassword());
        user.setModifiedOn(LocalDateTime.now().truncatedTo(ChronoUnit.MILLIS));

        User updateUser= userRepository.save(user);
        return modelMapper.map(updateUser, UserDTO.class);

    }

    @Override
    public List<UserDTO> getAllUser() {
        List<User> allUsers = userRepository.findAll();
        List<UserDTO> userDTOList = allUsers.stream().map(x -> modelMapper.map(x, UserDTO.class)).collect(Collectors.toList());
        return userDTOList;
    }

    @Override
    public UserDTO getUserById(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User" , "User Id" , userId));
        return modelMapper.map(user, UserDTO.class);
    }

    @Override
    public void deleteUser(Long userId) {
        userRepository.deleteById(userId);
        return;
    }
}
