package org.example.sharemate.item.storage.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.sharemate.item.Item;
import org.example.sharemate.item.ItemUpdateRequest;
import org.example.sharemate.item.exception.InvalidItemSharerIdException;
import org.example.sharemate.item.exception.ItemIdIsNotEqualToRequestIdException;
import org.example.sharemate.item.exception.ItemNoNameException;
import org.example.sharemate.item.exception.ItemNotFoundException;
import org.example.sharemate.item.storage.ItemRepository;
import org.example.sharemate.user.User;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Objects;

@Slf4j
@Primary
@Repository("itemDbRepository")
@RequiredArgsConstructor
public class ItemRepositoryDbImpl implements ItemRepository {
    private final JdbcTemplate jdbcTemplate;
    private static Integer idCounter = 0;

    @Override
    public Item save(Item item) {
        Integer id = generateId();
        String insertSql = "insert into items(id, name, description, available, owner_id) values (?, ?, ?, ?, ?)";
        jdbcTemplate.update(insertSql,
                id, item.getName(), item.getDescription(), item.getAvailable(), item.getOwner().getId());
        item.setId(id);
        log.info("Вещь: {}", item);
        return item;
    }

    @Override
    public Item getById(Integer id) {
        String sql = "select * from items where id = ?";
        Item item = jdbcTemplate.queryForObject(sql, ItemRepositoryDbImpl::ItemRowMapper, id);

        if (item != null) {
            return item;
        } else {
            throw new ItemNotFoundException("Вещь не была найдена в базе данных");
        }
    }

    @Override
    public List<Item> getAll() {
        String sql = "select * from items";
        List<Item> items = jdbcTemplate.query(sql, ItemRepositoryDbImpl::ItemRowMapper);

        if (!items.isEmpty()) {
            return items;
        } else {
            return List.of();
        }
    }

    @Override
    public Item update(Integer sharerId, Integer id, ItemUpdateRequest request) {
        Item item = getById(id);
        if (!item.getOwner().getId().equals(sharerId)) {
            throw new InvalidItemSharerIdException(String.format("Эта вещь не принадлежит пользователю с ID: %s", sharerId));
        }
        if (request.id().isPresent()) {
            if (!Objects.equals(item.getId(), request.id().get())) {
                throw new ItemIdIsNotEqualToRequestIdException(String.format("ID в запросе (%s) не соответствует ID в параметрах (%s)", request.id().get(), id));
            }
            String sql = "update items set id = ? where id = ?";
            jdbcTemplate.update(sql, request.id().get(), id);
            item.setId(request.id().get());
        }
        if (request.name().isPresent()) {
            if (request.name().get().isBlank()) {
                throw new ItemNoNameException("Не указано имя вещи для обновления!");
            }
            String sql = "update items set name = ? where id = ?";
            jdbcTemplate.update(sql, request.name().get(), id);
            item.setName(request.name().get());
        }
        if (request.description().isPresent()) {
            String sql = "update items set description = ? where id = ?";
            jdbcTemplate.update(sql, request.description().get(), id);
            item.setDescription(request.description().get());
        }
        if (request.available().isPresent()) {
            String sql = "update items set available = ? where id = ?";
            jdbcTemplate.update(sql, request.available().get(), id);
            item.setAvailable(request.available().get());
        }
        return item;
    }

    private static Item ItemRowMapper(ResultSet rs, int rowNum) throws SQLException {
        return new Item(
                Integer.parseInt(rs.getString("id")),
                rs.getString("name"),
                rs.getString("description"),
                rs.getBoolean("available"),
                rs.getObject("owner_id", User.class)
        );
    }

    private Integer generateId() {
        return ++idCounter;
    }
}
