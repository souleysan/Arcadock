FROM openjdk:29-ea-oraclelinux9
COPY ./src/ ./src/
RUN javac -d ./out/ ./src/DevineMot.java

# Elements de correction
RUN useradd --system --no-create-home user_devinemot
USER user_devinemot
# Elements de correction

CMD ["java", "-cp", "out", "src.DevineMot"]

# docker build -t image:tag .
# docker run -ti --rm -d conteneur:tag
