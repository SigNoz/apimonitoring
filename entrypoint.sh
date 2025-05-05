#!/bin/sh

exec java -javaagent:opentelemetry-javaagent.jar \
    -Dspring.profiles.active=dev \
    -Dotel.service.name=api-demo \
    -Dotel.traces.exporter=otlp \
    -Dotel.logs.exporter=otlp \
    -Dotel.exporter.otlp.protocol=grpc \
    -Dotel.exporter.otlp.endpoint=http://172.18.0.4:4317 \
    -Dotel.exporter.otlp.http.endpoint=http://172.18.0.4:4318 \
    -jar app.jar