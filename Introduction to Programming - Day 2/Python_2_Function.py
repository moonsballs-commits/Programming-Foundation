#function to input data, process data, and output data
import csv


def input_data(): #function to input data
    name = input("Name: ")
    if not name.replace(" ", "").isalpha():  #check if name contains only letters and spaces
        raise ValueError("Name only accepts letters.")
    age = int(input("Age: "))
    salary = float(input("Salary: "))
    return name, age, salary

def process_data(age, salary): #function to process data
    MIN_AGE = 21
    AUTO_ELIGIBLE_SALARY = 8_000_000 #use underscore for better readability
    MIN_SALARY = 3_000_000 #use underscore for better readability

    if age < MIN_AGE:
        decision = "Not eligible by age."
    elif salary >= AUTO_ELIGIBLE_SALARY:
        decision = "Eligible."
    elif salary >= MIN_SALARY:
        decision = "Manual review."
    else:
        decision = "Not eligible by income."
    return decision

def output_data(name, age, salary, decision): #function to output data
    print("\n==== Customer Data ====")
    print(f"Name: {name}")
    print(f"Age: {age}")
    print(f"Salary: {salary}")
    print(f"Status: {decision}")

def read_customers_from_csv(file_path):
    customers = []

    try:
        with open(file_path, 'r') as file:
            csv_reader = csv.DictReader(file)


            for row in csv_reader:
                name = row["name"]
                age = int(row["age"])
                salary = float(row["salary"])
                customers.append({'Name': name, 'Age': age, 'Salary': salary}) #print customer

        return customers
    
    except FileNotFoundError:
        print(f"Error: The file '{file_path}' was not found.")
        return []