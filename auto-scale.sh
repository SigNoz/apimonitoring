#!/bin/bash

# Configuration
NAMESPACE="default"
DEPLOYMENTS=("details-v1" "ratings-v1" "reviews-v1" "reviews-v2" "reviews-v3" "productpage-v1")
REVIEW_DEPLOYMENTS=("reviews-v1" "reviews-v2" "reviews-v3")
LOGS_DIR="logs"
PID_FILE="$LOGS_DIR/auto-scale.pid"
LOG_FILE="$LOGS_DIR/auto-scale.log"

# Create logs directory if it doesn't exist
mkdir -p "$LOGS_DIR"

# Function to log messages
log_message() {
    local timestamp=$(date '+%Y-%m-%d %H:%M:%S')
    echo "[$timestamp] $1" >> "$LOG_FILE"
    echo "[$timestamp] $1"
}

# Function to generate random wait time between min and max seconds
random_wait() {
    local min=$1
    local max=$2
    local wait_time=$((RANDOM % (max - min + 1) + min))
    log_message "Waiting for $wait_time seconds..."
    sleep $wait_time
}

# Function to handle script termination
cleanup() {
    log_message "Shutting down auto-scale daemon..."
    if [ -f "$PID_FILE" ]; then
        rm -f "$PID_FILE"
    fi
    exit 0
}

# Set up signal handlers
trap cleanup SIGTERM SIGINT

# Check if already running
if [ -f "$PID_FILE" ]; then
    if ps -p $(cat "$PID_FILE") > /dev/null; then
        echo "Auto-scale daemon is already running with PID $(cat "$PID_FILE")"
        exit 1
    else
        rm -f "$PID_FILE"
    fi
fi

# Write PID file
echo $$ > "$PID_FILE"
log_message "Auto-scale daemon started with PID $$"

# Main loop
while true; do
  RANDOM_INDEX=$((RANDOM % ${#DEPLOYMENTS[@]}))
  SELECTED_DEPLOYMENT="${DEPLOYMENTS[$RANDOM_INDEX]}"

  if [[ "$SELECTED_DEPLOYMENT" == reviews-* ]]; then
    log_message "Scaling down ALL reviews deployments..."
    for DEPLOY in "${REVIEW_DEPLOYMENTS[@]}"; do
      kubectl scale deployment "$DEPLOY" --replicas=0 -n "$NAMESPACE"
      log_message "Scaled down $DEPLOY"
    done

    random_wait 45 90  # Random wait between 45-90 seconds

    log_message "Scaling up ALL reviews deployments..."
    for DEPLOY in "${REVIEW_DEPLOYMENTS[@]}"; do
      kubectl scale deployment "$DEPLOY" --replicas=1 -n "$NAMESPACE"
      kubectl rollout status deployment "$DEPLOY" -n "$NAMESPACE"
      log_message "Scaled up $DEPLOY"
    done
  else
    log_message "Scaling down deployment: $SELECTED_DEPLOYMENT"
    kubectl scale deployment "$SELECTED_DEPLOYMENT" --replicas=0 -n "$NAMESPACE"
    log_message "Scaled down $SELECTED_DEPLOYMENT"

    random_wait 45 90  # Random wait between 45-90 seconds

    log_message "Scaling up deployment: $SELECTED_DEPLOYMENT"
    kubectl scale deployment "$SELECTED_DEPLOYMENT" --replicas=1 -n "$NAMESPACE"
    kubectl rollout status deployment "$SELECTED_DEPLOYMENT" -n "$NAMESPACE"
    log_message "Scaled up $SELECTED_DEPLOYMENT"
  fi

  log_message "Cycle complete."
  random_wait 20 60  # Random wait between 20-60 seconds before next cycle
  log_message "--------------------------------------"
done

