package com.app.service;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaMessageProducerServiceImpl implements KafkaMessageProducerService {
	
	@Autowired
	private KafkaTemplate<String, Object> kafaKafkaTemplate;
	
	@Override
	public void sendMessage(String message) {
		
		try {
			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MMM-yyyy hh:mm:ss");
			message = message+"--"+simpleDateFormat.format(new Date());
			kafaKafkaTemplate.send("demo-topic", message);
		} catch (Exception e) {
			throw e;
		}
	}

}
