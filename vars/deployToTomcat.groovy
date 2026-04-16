// This becomes: deployToTomcat()

def call(String warPath, String tomcatPath) {
    echo "========== Deploying to Tomcat =========="
    sh "cp ${warPath} ${tomcatPath}"
    sh "sudo systemctl restart tomcat10"
    echo "Deployment done!"
}
