# while True:
#     try:
#         nama = input("Nama: ")

#         if not all(c.isalpha() or c.isspace() for c in nama):
#             raise ValueError("Nama hanya boleh berisi huruf.")

#         age = int(input("age: "))
#         salary = float(input("Penghasilan: "))

#         print(f"Nama: {nama}")
#         print(f"age: {age}")
#         print(f"Penghasilan: {salary}")

#         if age < 21:
#             print("Not eligible by age")
#         elif salary >= 8_000_000:
#             print("Eligible")
#         elif salary >= 3_000_000:
#             print("Manual Review")
#         else:
#             print("Not eligible by income")

#     except ValueError as e:
#         if str(e) == "Nama hanya boleh berisi huruf.":
#             print(e)
#         else:
#             print("age dan salary harus berupa angka.")

#     answer = input("Want to reinput data? Y/N: ")

#     if answer.upper() == "N":
#         break

# def check_age(age):
#     MIN_AGE = 21
#     if age >= MIN_AGE:
#         print("Eligible by age")
#     else:
#         print("Not eligible by age")

# check_age(20)
# check_age(21)

while True:
    name = input("Nama: ")

    try:
        age = int(input("Age: "))
        salary = float(input("Salary: "))

        MIN_AGE = 21
        MIN_SALARY = 3_000_000
        ELIGIBLE_SALARY = 8_000_000

        # logic decision

        if age <= MIN_AGE:
            decision = "not eligible by age"
        elif salary >= ELIGIBLE_SALARY:
            decision = "eligible"
        elif salary >= MIN_SALARY:
            decision = "manual review"
        else:
            decision = "not eligible by income"

        print(f"{name} is {decision}") #ganti function
        print("====================================")

        answer = input("Want to reinput data? Y/N: ")

        if answer.upper() not in ["Y", "YES"]:
            break

    except ValueError:
        print("Age and Salary must be numbers.")