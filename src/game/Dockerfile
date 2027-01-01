FROM eclipse-temurin:21-jdk-alpine AS build
WORKDIR /src
COPY . .
RUN javac -encoding UTF-8 -d /out $(find . -name "*.java")

FROM eclipse-temurin:21-jre-alpine
RUN apk add --no-cache ttyd
COPY --from=build /out /app
EXPOSE 7681
CMD ["ttyd", "-W", "java", "-cp", "/app", "src.DevineMot"]