// This becomes a function: buildMaven()
// Call it from any Jenkinsfile!

def call(String goals = 'clean package') {
    echo "========== Maven Build =========="
    sh "mvn ${goals}"
    echo "Build completed!"
}
