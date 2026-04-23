package com.example.repository;

import com.example.entity.Contact;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class ContactRepository {

    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<Contact> rowMapper = (rs, rowNum) -> {
        Contact contact = new Contact();
        contact.setId(rs.getLong("id"));
        contact.setFirstName(rs.getString("first_name"));
        contact.setLastName(rs.getString("last_name"));
        contact.setEmail(rs.getString("email"));
        contact.setPhone(rs.getString("phone"));
        return contact;
    };

    public List<Contact> findAll() {
        String sql = "SELECT * FROM contacts_schema.contact ORDER BY id";
        return jdbcTemplate.query(sql, rowMapper);
    }

    public Contact findById(Long id) {
        String sql = "SELECT * FROM contacts_schema.contact WHERE id = ?";
        return jdbcTemplate.queryForObject(sql, rowMapper, id);
    }

    public void save(Contact contact) {
        String sql = """
                INSERT INTO contacts_schema.contact(first_name, last_name, email, phone)
                VALUES (?, ?, ?, ?)
                """;

        jdbcTemplate.update(sql,
                contact.getFirstName(),
                contact.getLastName(),
                contact.getEmail(),
                contact.getPhone());
    }

    public void update(Contact contact) {
        String sql = """
                UPDATE contacts_schema.contact
                SET first_name = ?, last_name = ?, email = ?, phone = ?
                WHERE id = ?
                """;

        jdbcTemplate.update(sql,
                contact.getFirstName(),
                contact.getLastName(),
                contact.getEmail(),
                contact.getPhone(),
                contact.getId());
    }

    public void deleteById(Long id) {
        String sql = "DELETE FROM contacts_schema.contact WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
}


