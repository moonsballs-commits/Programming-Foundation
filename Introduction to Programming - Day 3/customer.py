class customer:
    def __init__(self, name, age, salary, existing_loan):
        self.name = name
        self.age = age
        self.salary = salary
        self.existing_loan = existing_loan
    
    def calculate_dbr(self):
        dbr = (self.existing_loan / self.salary) * 100
        return dbr