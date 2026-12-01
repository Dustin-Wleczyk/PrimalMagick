# Primal Magick

This is an unofficial port to Minecraft 26.3 for NeoForge. The port was verified with NeoForge 26.3.0.102.

Credit for the original mod goes to **Verdus (daedalus4096)** and the upstream contributors. [Original project](https://github.com/daedalus4096/PrimalMagick) · [License and notices](LICENSE)

## Build the JAR

Install a Java 25 JDK and set `JAVA_HOME` to its installation directory. Run the commands from the repository root.

```sh
bash gradlew clean build test
```

The runtime JAR matches `neoforge/build/libs/primalmagick-neoforge-26.3-*.jar`. Use the regular JAR and skip classifiers such as `-sources`.

## Contribute to 26.3

Create a branch from `26.3`, build the JAR, and open a pull request against your fork’s `26.3` branch. Merge after review and checks pass.

```sh
git switch 26.3
git switch -c my-port-change
# Commit your changes before pushing.
git push -u origin my-port-change
gh pr create --base 26.3 --head my-port-change
```
