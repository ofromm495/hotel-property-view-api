package com.example.hotelpropertyview.mapper;

import com.example.hotelpropertyview.dto.request.ContactsRequest;
import com.example.hotelpropertyview.dto.response.ContactsResponse;
import com.example.hotelpropertyview.model.Contacts;
import org.springframework.stereotype.Component;

@Component
public class ContactMapper {
    public Contacts toEntity(ContactsRequest request) {
        return Contacts.builder()
                .phone(request.phone())
                .email(request.email())
                .build();
    }

    public ContactsResponse toResponse(Contacts contacts) {
        return new ContactsResponse(
                contacts.getPhone(),
                contacts.getEmail()
        );
    }
}
