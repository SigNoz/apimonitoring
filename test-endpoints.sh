#!/bin/bash

# Text colors
GREEN='\033[0;32m'
RED='\033[0;31m'
NC='\033[0m' # No Color

# Base URL
BASE_URL="http://localhost:8080/api"

# Function to simulate random errors
simulate_error() {
    local error_type=$((RANDOM % 5))
    case $error_type in
        0) # Timeout
            sleep 5
            return 1
            ;;
        1) # Rate limit
            return 429
            ;;
        2) # Server error
            return 500
            ;;
        3) # Bad request
            return 400
            ;;
        4) # Unauthorized
            return 401
            ;;
    esac
}

# Function to make a request and print only status code
make_request() {
    local endpoint=$1
    local should_simulate_error=$2
    
    if [ "$should_simulate_error" = "true" ]; then
        simulate_error
        error_code=$?
        if [ $error_code -ne 0 ]; then
            echo -e "${RED}$error_code${NC}"
            return
        fi
    fi
    
    status_code=$(curl -s -w "%{http_code}" -o /dev/null "$endpoint")
    
    if [ "$status_code" -ge 200 ] && [ "$status_code" -lt 300 ]; then
        echo -e "${GREEN}$status_code${NC}"
    else
        echo -e "${RED}$status_code${NC}"
    fi
}

# Function to test an endpoint with random error simulation
test_endpoint() {
    local endpoint=$1
    local should_simulate_error=$((RANDOM % 100 < 15))  # 15% chance of error
    
    if [ $should_simulate_error -eq 1 ]; then
        make_request "$endpoint" "true"
    else
        make_request "$endpoint" "false"
    fi
}

# Function to run all tests
run_tests() {
    # GitHub API Tests
    echo "Testing GitHub API endpoints..."
    
    # User related endpoints
    test_endpoint "${BASE_URL}/github/users/shivanshuraj1333"
    test_endpoint "${BASE_URL}/github/users/shivanshuraj1333/repos"
    test_endpoint "${BASE_URL}/github/users/shivanshuraj1333/followers"
    test_endpoint "${BASE_URL}/github/users/shivanshuraj1333/following"
    test_endpoint "${BASE_URL}/github/users/shivanshuraj1333/starred"
    test_endpoint "${BASE_URL}/github/users/shivanshuraj1333/events"
    
    # Repository related endpoints
    test_endpoint "${BASE_URL}/github/repos/shivanshuraj1333/kafka-opentelemetry-instrumentation"
    test_endpoint "${BASE_URL}/github/repos/shivanshuraj1333/kafka-opentelemetry-instrumentation/commits"
    test_endpoint "${BASE_URL}/github/repos/shivanshuraj1333/kafka-opentelemetry-instrumentation/issues"
    test_endpoint "${BASE_URL}/github/repos/shivanshuraj1333/kafka-opentelemetry-instrumentation/pulls"
    test_endpoint "${BASE_URL}/github/repos/shivanshuraj1333/kafka-opentelemetry-instrumentation/contributors"
    test_endpoint "${BASE_URL}/github/repos/shivanshuraj1333/kafka-opentelemetry-instrumentation/languages"
    test_endpoint "${BASE_URL}/github/repos/shivanshuraj1333/kafka-opentelemetry-instrumentation/readme"
    
    # Search related endpoints
    test_endpoint "${BASE_URL}/github/search/repositories?q=opentelemetry&sort=stars&order=desc"
    test_endpoint "${BASE_URL}/github/search/code?q=opentelemetry+language:java"
    test_endpoint "${BASE_URL}/github/search/issues?q=opentelemetry+is:open"
    
    # Organization related endpoints
    test_endpoint "${BASE_URL}/github/orgs/SigNoz"
    test_endpoint "${BASE_URL}/github/orgs/SigNoz/repos"
    test_endpoint "${BASE_URL}/github/orgs/SigNoz/members"

    # NASA API Tests
    test_endpoint "${BASE_URL}/nasa/apod"
    test_endpoint "${BASE_URL}/nasa/apod?date=2024-04-01"
    test_endpoint "${BASE_URL}/nasa/mars/photos?sol=1000"
    test_endpoint "${BASE_URL}/nasa/neo?startDate=2024-04-01&endDate=2024-04-07"

    # Reddit API Tests
    test_endpoint "${BASE_URL}/reddit/top/programming"
    test_endpoint "${BASE_URL}/reddit/new/programming"
    test_endpoint "${BASE_URL}/reddit/rising/programming"

    # HackerNews API Tests
    test_endpoint "${BASE_URL}/hackernews/top"
    test_endpoint "${BASE_URL}/hackernews/new"
    test_endpoint "${BASE_URL}/hackernews/best"
    test_endpoint "${BASE_URL}/hackernews/user/torvalds"
    test_endpoint "${BASE_URL}/hackernews/item/1"

    # Giphy API Tests
    test_endpoint "${BASE_URL}/giphy/search?q=cat&limit=10"
    test_endpoint "${BASE_URL}/giphy/trending?limit=10"
    test_endpoint "${BASE_URL}/giphy/random?tag=dog"

    # Joke API Tests
    test_endpoint "${BASE_URL}/jokes/random"
    test_endpoint "${BASE_URL}/jokes/random?category=Programming"
    test_endpoint "${BASE_URL}/jokes/categories"

    # Test endpoint for OpenTelemetry
    test_endpoint "${BASE_URL}/test/trace"
}

# Main loop
while true; do
    run_tests
    # Generate random delay between 10 and 180 seconds
    delay=$((RANDOM % 171 + 10))
    echo "Waiting ${delay} seconds before next run..."
    sleep $delay
done 