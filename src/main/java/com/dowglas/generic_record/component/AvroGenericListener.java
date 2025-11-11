package com.dowglas.generic_record.component;

import com.dowglas.generic_record.mapper.PessoaMapper;
import com.dowglas.generic_record.model.PessoaDTO;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.avro.generic.GenericRecord;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
@Slf4j
public class AvroGenericListener {

    private final PessoaMapper pessoaMapper;

    @KafkaListener(
            topics = "${app.kafka.topic}",
            groupId = "${spring.kafka.consumer.group-id}"
    )
    public void consume(final ConsumerRecord<GenericRecord, GenericRecord> record) {
        GenericRecord value = record.value();
        if (value == null) {
            return;
        }

        String operation = String.valueOf(value.get("op"));
        if ("r".equals(operation)) {
            return;
        }

        log.info("Operação: {}", operation);

        GenericRecord after = (GenericRecord) value.get("after");
        if (after == null) {
            return;
        }

        PessoaDTO pessoa = pessoaMapper.fromGenericRecord(after);
        log.info("Pessoa convertida: {}", pessoa);

        log.info("Processo finalizado para menssagem de key: {}", record.key());
    }
}
