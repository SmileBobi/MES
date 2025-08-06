FROM java:8

RUN ln -sf /usr/share/zoneinfo/Asia/Shanghai /etc/localtime
COPY --from=hengyunabc/arthas:latest /opt/arthas /opt/arthas

RUN echo 'Asia/Shanghai' > /etc/timezone

ADD target/mes-native-bootstrap-1.0-SNAPSHOT.jar /app.jar

EXPOSE 9080
EXPOSE 9177
EXPOSE 9999


ENV JAVA_OPTS="-Xms4g \
    -Xmx4g \
    -Xmn3g \
    -XX:MetaspaceSize=256M  \
    -XX:MaxMetaspaceSize=256m \
    -XX:SurvivorRatio=8 \
    -XX:-UseAdaptiveSizePolicy"

ENTRYPOINT java ${JAVA_OPTS}  -jar /app.jar --spring.profiles.active=default