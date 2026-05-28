# Big Data — DPA Labs

Labs from the **Data Processing & Analysis** course covering distributed computing, MapReduce, and Apache Pig.

## Structure

| Folder | Topic | Tech |
|--------|-------|------|
| `Lab3/` | RPC — Remote Calculator | Java (RMI) |
| `Lab4/` | RPC — Advanced RPC patterns | Java |
| `LAB5/` | Shared memory & inter-process communication | C |
| `LAB6/` | Data processing & analysis | Python, pandas |
| `lab7/` | MapReduce — Word count, log processing, avg word length | Java + Python streaming |
| `DPA Lab 8/` | MapReduce — Log analysis with custom Partitioner | Java |
| `lab 9/` | MapReduce — Inverted Index | Java |
| `L10 Pig/` | Apache Pig — ETL, ad campaign analysis (CTR, cost, keywords) | Pig Latin |
| `L11_PIG/` | Apache Pig — Orders, loyalty program, warehouse distance | Pig Latin |

## Highlights

- **MapReduce (Java):** custom Mapper/Reducer/Partitioner implementations on log files and text corpora
- **MapReduce (Python):** streaming mapper/reducer scripts
- **Apache Pig:** multi-lab ETL pipeline on advertising and e-commerce datasets — filtering, joining, grouping, UDFs, loyalty segmentation (Platinum/Gold/Silver), geographic distance calculation
- **RPC:** Java RMI client-server calculator

## Running Pig scripts (local mode)

```bash
pig -x local L10\ Pig/first_etl.pig
```

Pig runs in local mode — no Hadoop cluster needed.

## Running MapReduce (Java)

Compile and run with Hadoop:
```bash
hadoop com.sun.tools.javac.Main *.java
jar cf job.jar *.class
hadoop jar job.jar ClassName input/ output/
```
