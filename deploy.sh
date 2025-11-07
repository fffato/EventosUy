#!/bin/bash
#
# Compila y corre el ServidorCentral y compila y despliega a Tomcat las webs.
# Genera los archivos de WSIMPORT cuando se corre el script y los copia donde
# corresponda para cada web.

if [[ $1 == "" ]]; then
  echo "Espero el directorio de webapps de Tomcat."
  echo "El script debe llamarse asi"
  echo "./deploy.sh {webapps_dir}"
  exit
fi

serv_central_dir="./ServidorCentral"
serv_central_jar="target/\
ServidorCentral-0.0.1-SNAPSHOT-jar-with-dependencies.jar"
serv_central_addr="http://localhost:9128"
publishers=( "evento-pub" "pat-inst-pub" "user-pub" )

publisher_targets=(
  "./WebDinamica/src/main/java/publisher" 
  "./WebDinamicaMovil/src/main/java/publisher"
)

web_wars=( 
  "./WebDinamica/target/WebDinamica-0.0.1-SNAPSHOT.war"
  "./WebDinamicaMovil/target/NOMBRE DEL WAR DEL MOVIL ACA"
)

mvn -f $serv_central_dir/pom.xml package

java -jar $serv_central_dir/$serv_central_jar &

for target in "${publisher_targets[@]}"; do
  for publisher in "${publishers[@]}"; do 
    wsimport -keep -d $target $serv_central_addr/$publisher
  done
done

mvn -f "./WebDinamicaMovil/pom.xml" package
mvn -f "./WebDinamica/pom.xml" package

for war in "${web_wars[@]}"; do
  cp $war $1
done

