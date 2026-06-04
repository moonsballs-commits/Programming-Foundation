import unittest
from customer_helper import process_data

class test_loan_assessment(unittest.TestCase):
    def test_customer_not_eligible_by_age(self):
        result = process_data(20, 10_000_000)
        self.assertEqual(result, "Not eligible by age.")

    def test_costumer_eligible(self):
        result = process_data(25, 9_000_000)
        self.assertEqual(result, "Eligible.")
    
    def test_customer_manual_review(self):
        result = process_data(22, 5_000_000)
        self.assertEqual(result, "Manual review.")
    
    def test_customer_not_eligible_by_income(self):
        result = process_data(21, 2_000_000)
        self.assertEqual(result, "Not eligible by income.")

if __name__ == "__main__":
    unittest.main()
