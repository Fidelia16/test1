package com.data.login.Model;

import com.data.login.util.role;
import lombok.*;
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Customer {
    private long id;
    private String name;
    private String phone;
    private String gender;
    private String address;
    private String email;
    private role role;
}
