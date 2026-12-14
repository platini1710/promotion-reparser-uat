FROM registrysecaas.azurecr.io/secaas/eclipse-temurin:17.0.19-10-rockylinux10
WORKDIR /app

COPY jarvis-pangui-transformer-0.0.1.jar /app/jarvis-pangui-transformer.jar
# "-javaagent:/app/dd-java-agent.jar"
ENTRYPOINT ["java", "-XX:MaxRAMPercentage=70.0", "-XX:+UseContainerSupport", "-XX:+HeapDumpOnOutOfMemoryError", "-XX:HeapDumpPath=/dumps/oom.bin", "-jar", "/app/jarvis-pangui-transformer.jar"]
