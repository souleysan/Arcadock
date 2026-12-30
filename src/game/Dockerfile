FROM openjdk:29-ea-oraclelinux9
COPY ./src/ ./src/
RUN javac -d ./out/ ./src/DevineMot.java

CMD ["java", "-cp", "src.DevineMot"]

# docker build -t image:tag .
# docker run -ti --rm -d conteneur:tag