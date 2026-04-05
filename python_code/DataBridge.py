def receive_data():
    file = open("/Users/colbysonnier/Documents/repos/Java/Projects/custom-java-python-bridge/bridge.txt")
    data = file.read()
    return data


def send_data(data):
    if type(data) == "int":
        file = open("bridge.txt", "w")
        file.write(data)
    else:
        data = str(data)
        file = open("bridge.txt", "w")
        file.write(data)
