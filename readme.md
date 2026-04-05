# custom-java-python-bridge

A lightweight IPC (inter-process communication) bridge between Java and Python using a shared text file as the message bus.

Built from scratch — no libraries, no frameworks. Just two programs, two languages, one file.

---

## Why

I wanted to understand how two programs running different language runtimes could communicate without relying on a pre-built solution. Instead of importing a library, I built the bridge myself to see how it actually works under the hood.

---

## AI Use
All code in this project is 100% human written. AI was used as a tool for learning and for writing sections of the readme file.
---

## How It Works

`bridge.txt` acts as a shared message bus. Both programs read from and write to it using the logic in their respective `DataBridge` files, which handle all the file I/O internally.

---

## Project Structure
custom-java-python-bridge/
├── bridge.txt              # Shared message bus
├── java_code/
│   ├── Main.java           # Java entry point
│   └── DataBridge.java     # Java-side file I/O handler
└── python_code/
├── Main.py             # Python entry point
└── DataBridge.py       # Python-side file I/O handler

---

## Using It

1. Generate some data using one of the languages. Send it to the other by passing it as an argument in the send_data() method.
2. Now get the data in the other language using the receive_data() method and use it however you like.
3. Data can be passed back and forth between languages as many times as you like.

The working directory should be the project root (where `bridge.txt` lives).

---

## Example

The default example: Java sends a number to Python, Python adds 1, sends it back.
```java
// Main.java
String data = DataBridge.receive_data();
int intData = Integer.parseInt(data) + 1;
DataBridge.send_data(intData);
```
```python
# Main.py
data = DataBridge.receive_data()
DataBridge.send_data(int(data) + 1)
```

---

## Tradeoffs & What I'd Do Differently at Scale

This approach works, but it has limitations:

| Concern | This project | Production alternative |
|---|---|---|
| Throughput | Slow (disk I/O per message) | Sockets, named pipes |
| Concurrency | Not safe | Message queues (ZeroMQ, RabbitMQ) |
| Latency | High | Unix domain sockets |
| Reliability | No guarantees | gRPC, REST API |

The point wasn't to build something production-ready. It was to understand the problem. A shared file strips away all the abstraction and forces you to think about what IPC actually is: two processes agreeing on where to look for data.