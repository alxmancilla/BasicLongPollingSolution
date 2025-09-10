var app = angular.module('notificationApp', []);

app.controller('NotificationController', function($http, $interval, $timeout) {
    var self = this;
    self.userId = 'testuser'; // Default user for demo
    self.count = 0;
    var polling = false;

    // Long polling function
    function pollCount() {
        if (!self.userId) return;
        polling = true;
        $http.get('http://localhost:8080/notifications/count', { params: { userId: self.userId } })
            .then(function(response) {
                self.count = response.data.count;
                // Poll again every 10 seconds (for near real-time updates, less aggressive)
                $timeout(pollCount, 10000);
            }, function() {
                // On error, retry after 2 seconds
                $timeout(pollCount, 2000);
            });
    }

    // Start polling
    pollCount();

    self.markAllAsRead = function() {
        $http.post('http://localhost:8080/notifications/read', null, { params: { userId: self.userId } })
            .then(function() {
                self.count = 0;
            });
    };

    self.generateNotification = function() {
        if (!self.userId) return;
        $http.post('http://localhost:8080/notifications/generate', null, {
            params: { userId: self.userId, message: 'Test notification at ' + new Date().toLocaleTimeString() }
        });
    };
});
