package ecomapplication.Ecommerce.service;

import ecomapplication.Ecommerce.dto.AddressDTO;
import ecomapplication.Ecommerce.dto.UserRequestDTO;
import ecomapplication.Ecommerce.dto.UserResponseDTO;
import ecomapplication.Ecommerce.model.Address;
import ecomapplication.Ecommerce.repository.UserRepository;
import ecomapplication.Ecommerce.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public List<UserResponseDTO> fetchAllUsers(){

        return userRepository.findAll().stream()
                .map(this::mapToUserResponse)
                .collect(Collectors.toList());


    }

    public void addUser(UserRequestDTO userRequestDTO){
        User user = new User();
        updateUserFromRequest(user,userRequestDTO);
        userRepository.save(user);
    }

    private void updateUserFromRequest(User user, UserRequestDTO userRequestDTO) {
        user.setFirstName(userRequestDTO.getFirstName());
        user.setLastName(userRequestDTO.getLastName());
        user.setEmail(userRequestDTO.getEmail());
        user.setPhone(userRequestDTO.getPhone());
        if (userRequestDTO.getAddress() !=null ){
            Address address = new Address();
            address.setStreet(userRequestDTO.getAddress().getStreet());
            address.setCity(userRequestDTO.getAddress().getCity());
            address.setCountry(userRequestDTO.getAddress().getCountry());
            address.setZipcode(userRequestDTO.getAddress().getZipcode());
            address.setState(userRequestDTO.getAddress().getState());
            user.setAddress(address);
        }
    }

    public Optional<UserResponseDTO> fetchUser(Long id){
        return userRepository.findById(id)
                .map(this::mapToUserResponse);
    }
    public boolean updateUser(Long id , UserRequestDTO updatedUserRequestDTO){
        return userRepository.findById(id)
                .map(existingUser -> {
                    updateUserFromRequest(existingUser,updatedUserRequestDTO);
                    userRepository.save(existingUser);
                    return true;
                }).orElse(false);
    }

    private UserResponseDTO mapToUserResponse(User user){
        UserResponseDTO response = new UserResponseDTO();
        response.setId(String.valueOf(user.getId()));
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());
        response.setEmail(user.getEmail());
        response.setPhone(user.getPhone());
        response.setRole(user.getRole());

        if(user.getAddress() != null){
            AddressDTO addressDTO = new AddressDTO();
            addressDTO.setCity(user.getAddress().getCity());
            addressDTO.setState(user.getAddress().getState());
            addressDTO.setCountry(user.getAddress().getCountry());
            addressDTO.setZipcode(user.getAddress().getState());
            addressDTO.setStreet(user.getAddress().getStreet());
            response.setAddress(addressDTO);

        }

        return response;

    }






}
