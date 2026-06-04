#######################################################################################################
# from Python_2_Function import input_data, process_data, output_data

# def main():
#     while True:
#         try:
#             name, age, salary = input_data()
#             decision = process_data(age, salary)
#             output_data(name, age, salary, decision)

#         except ValueError as e:
#             print(e)

#         answer = input("\nWanna reinput data? Y/N: ")
#         if answer.upper() == "N":
#             break

# main()
#######################################################################################################
# import csv

# def read_csv(file_path):
#     customers = []

#     try:
#         with open(file_path, 'r') as file:
#             csv_reader = csv.DictReader(file)

#             for row in csv_reader:
#                 name = row["name"]
#                 age = int(row["age"])
#                 salary = float(row["salary"])

#                 customers.append({'Name': name, 'Age': age, 'Salary': salary}) #print customer
                
#     except FileNotFoundError:
#         print(f"Error: The file '{file_path}' was not found.")
#         return []
    
#     return customers

# customers = read_csv(r'D:/Code/Introduction to Programming - Day 2/Customer.csv')

# for customer in customers:
#     name = customer["Name"]
#     age = customer["Age"]
#     salary = customer["Salary"]
    
#     print(f"Name: {name}, Age: {age}, Salary: {salary}")

# data = read_csv(r'D:/Code/Introduction to Programming - Day 2/Customer.csv')

# print(data)
#######################################################################################################

import sys

from Python_2_Function import input_data, process_data, output_data, read_customers_from_csv

if len(sys.argv) < 2:
    print("Usage: python {sys.argv[0]} <filename>")
else:
    filename = sys.argv[1]
    data = read_customers_from_csv(filename)

    if len(data) == 0:
        exit
    
    for row in data:
        name = row["Name"]
        age = row["Age"]
        salary = row["Salary"]

        decision = process_data(age, salary)
        output_data(name, age, salary, decision)