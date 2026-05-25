echo 'Kompelerar java appen'
mvn clean package

echo 'startar singleton'
clear
java -jar ./target/Observer-1.0-SNAPSHOT.jar
