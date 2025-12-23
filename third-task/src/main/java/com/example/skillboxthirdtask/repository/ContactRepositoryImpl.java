package com.example.skillboxthirdtask.repository;

import com.example.skillboxthirdtask.entity.Contact;
import com.example.skillboxthirdtask.mapper.ContactRowMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ContactRepositoryImpl implements ContactRepository {

    private final JdbcTemplate jdbcTemplate;
    private final ContactRowMapper contactRowMapper;

    private static final String SCHEMA = "contacts_schema";
    private static final String TABLE = SCHEMA + ".contact";

    @Override
    public List<Contact> findAll() {
        String sql = "SELECT id, first_name, last_name, email, phone FROM " + TABLE + " ORDER BY id";
        return jdbcTemplate.query(sql, contactRowMapper);
    }

    @Override
    public Optional<Contact> findById(Long id) {
        String sql = "SELECT id, first_name, last_name, email, phone FROM " + TABLE + " WHERE id = ?";
        List<Contact> contacts = jdbcTemplate.query(sql, contactRowMapper, id);
        return contacts.isEmpty() ? Optional.empty() : Optional.of(contacts.get(0));
    }

    @Override
    public Contact insert(Contact contact) {
        String sql = "INSERT INTO " + TABLE + " (first_name, last_name, email, phone) VALUES (?, ?, ?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, contact.getFirstName());
            ps.setString(2, contact.getLastName());
            ps.setString(3, contact.getEmail());
            ps.setString(4, contact.getPhone());
            return ps;
        }, keyHolder);

        Long generatedId = keyHolder.getKey() != null ? keyHolder.getKey().longValue() : null;
        contact.setId(generatedId);
        return contact;
    }

    @Override
    public Contact update(Contact contact) {
        String sql = "UPDATE " + TABLE + " SET first_name = ?, last_name = ?, email = ?, phone = ? WHERE id = ?";
        jdbcTemplate.update(sql,
                contact.getFirstName(),
                contact.getLastName(),
                contact.getEmail(),
                contact.getPhone(),
                contact.getId());
        return contact;
    }

    @Override
    public void deleteById(Long id) {
        String sql = "DELETE FROM " + TABLE + " WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
}
