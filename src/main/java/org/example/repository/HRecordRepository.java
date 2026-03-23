package org.example.repository;

import software.amazon.awssdk.services.rdsdata.RdsDataClient;
import software.amazon.awssdk.services.rdsdata.model.ExecuteStatementRequest;
import software.amazon.awssdk.services.rdsdata.model.Field;
import software.amazon.awssdk.services.rdsdata.model.SqlParameter;

public class HRecordRepository {
    private final RdsDataClient client = RdsDataClient.create();

    private final String resourceArn = System.getenv("DB_CLUSTER_ARN");
    private final String secretArn = System.getenv("DB_SECRET_ARN");
    private final String database = System.getenv("DB_NAME");

    public void save(String heartRate) {

        ExecuteStatementRequest request = ExecuteStatementRequest.builder()
                .resourceArn(resourceArn)
                .secretArn(secretArn)
                .database(database)
                .sql("INSERT INTO metrics(heartRate) VALUES(:heartRate)")
                .parameters(
                        SqlParameter.builder()
                                .name("heartRate")
                                .value(Field.builder().stringValue(heartRate).build())
                                .build()
                )
                .build();

        client.executeStatement(request);
    }
}
