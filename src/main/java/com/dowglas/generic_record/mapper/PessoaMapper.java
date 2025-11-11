package com.dowglas.generic_record.mapper;

import com.dowglas.generic_record.model.PessoaDTO;
import org.apache.avro.generic.GenericRecord;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;

@Mapper(componentModel = "spring")
public interface PessoaMapper {

    PessoaMapper INSTANCE = Mappers.getMapper(PessoaMapper.class);

    @Mapping(target = "id", expression = "java((Integer) record.get(\"id\"))")
    @Mapping(target = "cpf", expression = "java(record.get(\"cpf\") != null ? record.get(\"cpf\").toString() : null)")
    @Mapping(target = "email", expression = "java(record.get(\"email\") != null ? record.get(\"email\").toString() : null)")
    @Mapping(target = "telefone", expression = "java(record.get(\"telefone\") != null ? record.get(\"telefone\").toString() : null)")
    @Mapping(target = "enderecoId", expression = "java((Integer) record.get(\"endereco_id\"))")
    @Mapping(target = "dataNascimento", expression = "java(toLocalDate((Long) record.get(\"data_nascimento\")))")
    @Mapping(target = "dataCriacao", expression = "java(toLocalDateTime((Long) record.get(\"data_criacao\")))")
    @Mapping(target = "dataAtualizacao", expression = "java(toLocalDateTime((Long) record.get(\"data_atualizacao\")))")
    PessoaDTO fromGenericRecord(GenericRecord record);

    default LocalDate toLocalDate(Long epochMicros) {
        if (epochMicros == null) return null;
        return Instant.ofEpochMilli(epochMicros / 1_000_000)
                .atZone(ZoneId.systemDefault())
                .toLocalDate();
    }

    default LocalDateTime toLocalDateTime(Long epochMicros) {
        if (epochMicros == null) return null;
        return Instant.ofEpochMilli(epochMicros / 1_000_000)
                .atZone(ZoneId.systemDefault())
                .toLocalDateTime();
    }
}
