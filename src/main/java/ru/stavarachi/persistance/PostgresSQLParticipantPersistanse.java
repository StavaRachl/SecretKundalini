package ru.stavarachi.persistance;

import org.intellij.lang.annotations.Language;
import org.jetbrains.annotations.NotNull;
import ru.stavarachi.database.DatabaseManager;
import ru.stavarachi.domain.Participant;
import ru.stavarachi.port.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PostgresSQLParticipantPersistanse implements Repository<Participant, Long> {
    private final DatabaseManager databaseManager;

    public PostgresSQLParticipantPersistanse(DatabaseManager databaseManager) {
        this.databaseManager = databaseManager;
    }

    @Override
    public List<Participant> findAll() {
        @Language("SQL")
        String sql = """
                SELECT * FROM participants
                """;

        List<Participant> participantList = new ArrayList<>();

        try (
                Connection connection = databaseManager.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery()
        ) {
            while (resultSet.next()) {
                Participant participant = new Participant(
                        resultSet.getLong("chat_id"),
                        resultSet.getString("username"),
                        null,
                        null,
                        resultSet.getBoolean("free")
                );

                participantList.add(participant);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return participantList;
    }

    @Override
    public void save(@NotNull Participant entity) {
        @Language("SQL")
        String sql = """
                INSERT INTO participants (chat_id, username)
                VALUES(?, ?)
                ON CONFLICT (chat_id) DO NOTHING
                """;

        try (
                Connection connection = databaseManager.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setLong(1, entity.getChatId());
            statement.setString(2, entity.getUsername());

            statement.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<Participant> findById(Long aLong) {
        @Language("SQL")
        String sql = """
                SELECT * FROM participants WHERE chat_id = ?
                """;

        try (
                Connection connection = databaseManager.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setLong(1, aLong);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                return Optional.of(new Participant(
                        resultSet.getLong(1),
                        resultSet.getString(2),
                        resultSet.getLong(3),
                        resultSet.getString(4),
                        resultSet.getBoolean(5)
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return Optional.empty();
    }

    @Override
    public void update(@NotNull Participant entity) {
        @Language("SQL")
        String sql = """
                UPDATE participants
                SET recipient_username = ?, recipient_id = ?
                WHERE chat_id = ?
                """;

        try (
                Connection connection = databaseManager.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setString(1, entity.getUsername());
            statement.setLong(2, entity.getRecipientId());
            statement.setLong(3, entity.getChatId());

            statement.executeQuery();
        } catch (SQLException e) {

            throw new RuntimeException(e);
        }
    }
}
