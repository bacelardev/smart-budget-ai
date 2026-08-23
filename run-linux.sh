#!/usr/bin/env bash
set -e

if [ -z "$OPENAI_API_KEY" ]; then
  echo "Defina OPENAI_API_KEY antes de iniciar a aplicação."
  exit 1
fi

docker compose up -d
gradle bootRun
