# customers = ["esith", "asdy", "grase"]

# for customer_a in customers:
#     for customer_b in customers:
#         for customer_c in customers:
#           print(customer_a, customer_b, customer_c)
##########################################################

applicants = [
    "Rina",
    "Budi",
    "Andi",
    "Sari"
]

existing_loans = [
    "Budi",
    "Budi",
    "Sari"
]

def status_assess ():

    for name in applicants:
        if name in existing_loans:
            print(name, "Manual Review")
        else:
            print(name, "Normal")

status_assess()