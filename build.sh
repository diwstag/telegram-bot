#!/bin/bash

# Скрипт для сборки проекта с правильной версией Java

# Находим Java 21
JAVA_21_HOME=$(/usr/libexec/java_home -v 21 2>/dev/null)

if [ -z "$JAVA_21_HOME" ]; then
    echo "Ошибка: Java 21 не найдена. Установите Java 21 для сборки проекта."
    exit 1
fi

echo "Используется Java: $JAVA_21_HOME"
export JAVA_HOME="$JAVA_21_HOME"
export PATH="$JAVA_HOME/bin:$PATH"

# Запускаем Maven с переданными аргументами
mvn "$@"

