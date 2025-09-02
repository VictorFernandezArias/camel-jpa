package com.redhat.training.processor;

import com.redhat.training.model.Payment;
import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component("paymentFraudAnalyzer")
public class PaymentFraudAnalyzer implements Processor {

    private static final BigDecimal FRAUD_THRESHOLD = new BigDecimal("10000");

    @Override
    public void process(Exchange exchange) throws Exception {
        // Obtenemos el objeto Payment del cuerpo del mensaje
        Payment payment = exchange.getIn().getBody(Payment.class);

        // Lógica simple de detección de fraude
        BigDecimal amount = payment.getAmount();
        double score;

        if (amount.compareTo(FRAUD_THRESHOLD) > 0) {
            // Monto muy alto, alta probabilidad de fraude
            score = 95.0;
        } else {
            // Monto normal, baja probabilidad
            score = 10.0;
        }

        // Añadimos el puntaje como un header al mensaje para usarlo en el siguiente paso
        exchange.getIn().setHeader("fraudScore", score);
    }
}
