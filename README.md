# javabasicsrefresh

## Run locally (macOS)

Install a JDK (Java 21 or newer). On this Apple silicon Mac, download the
macOS aarch64 `.pkg` installer from
[Eclipse Temurin](https://adoptium.net/temurin/releases/?version=21&os=mac&arch=aarch64&package=jdk&jvm_impl=hotspot)
and open the downloaded package.

Open a new Terminal window and verify the installation:

```sh
java -version
javac -version
```

From the project root, compile and run the example:

```sh
mkdir -p out
javac -d out src/HelloWorld.java
java -cp out HelloWorld
```
