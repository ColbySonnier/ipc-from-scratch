import DataBridge

# Write your code below here
# Directions: 
# 1. Use DataBridge.send_data("my data") to send data to Java program
# 2. Use DataBridge.receive_data to receive data sent by Java program


# Example - receive a number from Java program, add 1 to it, and
#           send it back to the Java program

data = DataBridge.receive_data()
data = int(data) + 1

DataBridge.send_data(data)


