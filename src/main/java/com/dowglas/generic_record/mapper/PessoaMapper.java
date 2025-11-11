package com.dowglas.generic_record.mapper;

import com.dowglas.generic_record.model.PessoaDTO;
import org.apache.avro.generic.GenericRecord;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;

@Mapper(componentModel = "spring")
public interface PessoaMapper {

    PessoaMapper INSTANCE = Mappers.getMapper(PessoaMapper.class);

    default PessoaDTO fromGenericRecord(GenericRecord record) {
        if (record == null) {
            return null;
        }

        PessoaDTO dto = new PessoaDTO();

        dto.setId(getInt(record, "id"));
        dto.setCpf(getString(record, "cpf"));
        dto.setEmail(getString(record, "email"));
        dto.setTelefone(getString(record, "telefone"));
        dto.setEnderecoId(getInt(record, "endereco_id"));

        dto.setDataNascimento(toLocalDate(getLong(record, "data_nascimento")));
        dto.setDataCriacao(toLocalDateTime(getLong(record, "data_criacao")));
        dto.setDataAtualizacao(toLocalDateTime(getLong(record, "data_atualizacao")));

        return dto;
    }

    private static String getString(GenericRecord record, String field) {
        Object value = record.get(field);
        if (value instanceof GenericRecord nested && nested.get("string") != null) {
            return nested.get("string").toString();
        }
        return value != null ? value.toString() : null;
    }

    private static Integer getInt(GenericRecord record, String field) {
        Object value = record.get(field);
        if (value instanceof GenericRecord nested && nested.get("int") != null) {
            return (Integer) nested.get("int");
        }
        if (value instanceof Integer) return (Integer) value;
        return null;
    }

    private static Long getLong(GenericRecord record, String field) {
        Object value = record.get(field);
        if (value instanceof GenericRecord nested && nested.get("long") != null) {
            return (Long) nested.get("long");
        }
        if (value instanceof Long) return (Long) value;
        return null;
    }

    private static LocalDate toLocalDate(Long epoch) {
        if (epoch == null) return null;
        return Instant.ofEpochMilli(epoch / 1_000_000).atZone(ZoneId.systemDefault()).toLocalDate();
    }

    private static LocalDateTime toLocalDateTime(Long epoch) {
        if (epoch == null) return null;
        return Instant.ofEpochMilli(epoch / 1_000_000).atZone(ZoneId.systemDefault()).toLocalDateTime();
    }
}
