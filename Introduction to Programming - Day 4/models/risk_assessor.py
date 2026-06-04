class risk_assessor:
    def assess(self, customer):
        if customer.age < 21:
            return "Not Eligible"
        elif customer.salary >= 8_000_000:
            return "Eligible"
        elif customer.salary >= 3_000_000:
            return "Manual Review"
        else:
            return "Not Eligible"
        
        