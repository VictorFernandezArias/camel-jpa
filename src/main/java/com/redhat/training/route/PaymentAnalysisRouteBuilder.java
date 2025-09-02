package com.redhat.training.route;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class PaymentAnalysisRouteBuilder extends RouteBuilder {

    @Override
    public void configure() throws Exception {
        // 1. CONSUMIDOR JPA: Lee pagos de la base de datos que no han sido procesados.
        // Lee la tabla 'payments' y crea un objeto Payment por cada fila.
        from("jpa:com.redhat.training.model.Payment"
                + "?consumer.namedQuery=getNewPayments" // Usa una consulta nombrada para eficiencia
                + "&consumeDelete=false"                 // No borra el registro, lo marcamos como procesado
                + "&consumer.delay=5000"                 // Revisa la base de datos cada 5 segundos
                + "&consumeLockEntity=false")
            .routeId("jpa-sql-route")

            // Log para ver qué estamos procesando
            .log("Procesando pago: ${body}")

            // 2. PROCESADOR: Ejecuta la lógica de negocio para analizar el fraude.
            // Este procesador añadirá el header 'fraudScore' al mensaje.
            .process("paymentFraudAnalyzer")

            // 3. PRODUCTOR SQL: Actualiza la tabla de análisis con el resultado.
            // Usa placeholders para tomar valores del mensaje actual.
            .to("sql:UPDATE payment_analysis SET fraud_score=:#${headers.fraudScore}, "
                    + "analysis_status='Completed' WHERE payment_id=:#${body.id}")

            .log("Análisis completado para el pago ID: ${body.id} con puntaje: ${headers.fraudScore}");

    }
}
