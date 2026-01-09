package com.ficohsa.salientes.infrastructure.batch.readers;

import com.ficohsa.salientes.domain.model.Transaction;

import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.database.JdbcCursorItemReader;
import org.springframework.batch.item.database.builder.JdbcCursorItemReaderBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.RowMapper;

import javax.sql.DataSource;
import java.sql.ResultSet;
import java.sql.SQLException;

@Configuration
public class JdbcTransactionReader {
    
    private static final int CHUNK_SIZE = 100;
    
@Bean
public ItemReader<Transaction> transactionReader(DataSource dataSource) {
    JdbcCursorItemReader<Transaction> reader = new JdbcCursorItemReader<>();
    reader.setDataSource(dataSource);
    
    // Usa sintaxis H2 válida
    String sql = """
        SELECT
            id,
            transaction_id,
            amount,
            currency,
            account_number,
            account_type,
            transaction_date,
            status,
            merchant_name,
            merchant_country
        FROM transactions
        WHERE status = 'PENDING'
        AND transaction_date >= DATEADD('DAY', -1, CURRENT_TIMESTAMP)
        ORDER BY transaction_date
        """;
    
    reader.setSql(sql);
    reader.setRowMapper(new BeanPropertyRowMapper<>(Transaction.class));
    reader.setFetchSize(100);
    
    return reader;
}
    
    private static class TransactionRowMapper implements RowMapper<Transaction> {
        @Override
        public Transaction mapRow(ResultSet rs, int rowNum) throws SQLException {
            return Transaction.builder()
                .id(rs.getLong("id"))
                .transactionId(rs.getString("transaction_id"))
                .amount(rs.getBigDecimal("amount"))
                .currency(rs.getString("currency"))
                .accountNumber(rs.getString("account_number"))
                .accountType(rs.getString("account_type"))
                .transactionDate(rs.getTimestamp("transaction_date").toLocalDateTime())
                .status(rs.getString("status"))
                .merchantName(rs.getString("merchant_name"))
                .merchantCountry(rs.getString("merchant_country"))
                .build();
        }
    }
}