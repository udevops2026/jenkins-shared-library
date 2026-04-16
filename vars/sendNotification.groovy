// This becomes: sendNotification()

def call(String status, String appName) {
    echo "========== Sending Notification =========="
    if (status == 'SUCCESS') {
        echo "✅ ${appName} deployed successfully!"
    } else {
        echo "❌ ${appName} deployment FAILED!"
    }
}
