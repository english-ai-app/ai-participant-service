export JAVA_HOME="/c/Program Files/Java/jdk-21"
export PATH="$JAVA_HOME/bin:$PATH"
mvn clean package -DskipTests
/c/Users/Admin/.m2/wrapper/dists/apache-maven-3.9.16-bin/5grr65jo27hi51sujmtcldfovl/apache-maven-3.9.16/bin/mvn.cmd clean package -DskipTests
docker build -t 10.120.254.101:8297/saga-mobile-frequent-service:2.3.23 .
docker push 10.120.254.101:8297/saga-mobile-frequent-service:2.3.23
