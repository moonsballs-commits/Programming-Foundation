import csv
from models.customer import customer
from models.risk_assessor import risk_assessor

def read_csv(file_path):
    customers = []

    try:
        with open(file_path, 'r') as file:
            csv_reader = csv.DictReader(file)

            for row in csv_reader:
                customers.append(
                    customer(
                        row["name"],
                        int(row["age"]),
                        float(row["salary"])
                    )
                )

    except FileNotFoundError:
        print(f"Error: The file '{file_path}' was not found.")
        return []
    
    return customers

def update_summary(summary, decision):
    summary[decision] += 1

def print_summary(summary):
    print("\nSummary:")
    print(summary)

file_path = input("Path: ")

customers = read_csv(file_path)

assessor = risk_assessor()

summary = {
    "Eligible": 0,
    "Not Eligible": 0,
    "Manual Review": 0
}

for c in customers:
    decision = assessor.assess(c)
    update_summary(summary, decision)

    print("=== Customer Data ===")
    print(f"Name: {c.name}")
    print(f"Age: {c.age}")
    print(f"Salary: {c.salary}")
    print(f"Status: {assessor.assess(c)}\n")
    
print(summary)