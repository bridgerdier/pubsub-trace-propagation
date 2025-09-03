FROM gradle:8.10-jdk21-alpine AS build
WORKDIR /app
ENV file.encoding=utf-8
ENV TZ=Europe/Berlin
RUN ln -sf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone

COPY build.gradle .
COPY settings.gradle .
COPY src src
COPY *.json ./
COPY *.ts ./
COPY *.js ./

RUN --mount=id=gradle,type=cache,target=/home/gradle/.gradle gradle --info build -x test
RUN java -Djarmode=layertools -jar /app/build/libs/poc-0.0.1-SNAPSHOT.jar extract --destination extractedjar

FROM amazoncorretto:21-alpine AS run
WORKDIR /app

ENV file.encoding=utf-8
ENV TZ=Europe/Berlin
RUN ln -sf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone
# Set the active profile to DEV by default, can be overwritten by setting the environment variable SPRING_PROFILES_ACTIVE in the docker run command!

COPY --from=build /app/extractedjar/* ./
ENTRYPOINT ["java", "-XX:TieredStopAtLevel=1","org.springframework.boot.loader.launch.JarLauncher"]
