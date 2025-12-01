import mysql.connector
from mysql.connector import Error

DB_CONFIG = {
    'host' : 'localhost',
    'database' : 'click',
    'user' : 'click',
    'password' : '123456'
}

def create_db_connection():
    connection = None
    try:
        connection = mysql.connector.connect(**DB_CONFIG)
        if connection.is_connected():
            print("MySQL Database connection successful")
        return connection
    except Error as e:
        print(f"Error connecting to MySQL : {e}")
        return None