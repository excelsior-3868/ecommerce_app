package ecomapplication.Ecommerce.dto;

import ecomapplication.Ecommerce.model.UserRole;
import lombok.Data;

@Data
public class UserRequestDTO {
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private AddressDTO address;



}
