# class Customer:
#     def __init__(self, name, age, salary, existing_loan):
#         self.name = name
#         self.age = age
#         self.salary = salary
#         self.existing_loan = existing_loan

#     def show_summary(self):
#         print("Name:", self.name)
#         print("Age:", self.age)
#         print("Salary:", self.salary)
#         print("Existing Loan:", self.existing_loan)
    
#     def calculate_dbr(self):
#         dbr = (self.existing_loan / self.salary) * 100
#         return dbr
##############################################################################
from customer import customer
from risk_assessor import risk_assessor

customer = customer("Edith", 21, 8_500_000, 9_000_000)
risk_assessor = risk_assessor()

print("===== Customer Data =====")
print(f"Name: {customer.name}")
print(f"Age: {customer.age}")
print(f"Salary: {customer.salary}")
print(f"Existing Loan: {customer.existing_loan}")
print(f"DBRL: {customer.calculate_dbr()}")
print(f"Status: {risk_assessor.assess(customer)}")
print("=========================")