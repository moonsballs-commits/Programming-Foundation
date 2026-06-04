    # a = 10
    # b = 3

    # print(a + b) # 13
    # print(a - b) # 7
    # print(a * b) # 30
    # print(a / b) # 3.3333333333333335

# age = 22
# salary = 400000
# MIN_AGE = 21
# MIN_SALARY = 300000

# print(not True)
# print(not age != MIN_AGE)
# print(not salary > MIN_SALARY)

# age = 22
# MIN_AGE = 21

# if age >= MIN_AGE:
#     print("Eligible by age")
# else:
#     print("Not eligible by age")


# huruf = input("Huruf: ").lower()

# if huruf in 'aiueo':
#     print(huruf, "Huruf vokal")
# else:
#     print(huruf, "Huruf konsonan")

# str = "hello"
# print(str)

# print(str[0])
# print(str[1])
# print(str[2])
# print(str[3])
# print(str[4])
# print(str[1:4])
# print(str[1:3])

# Nama = input("Nama: ").upper
# Umur = input("Umur: ")
# Penghasilan = input("Penghasilan: ")
# MIN_AGE = 21
# MIN_SALARY = 3000000

# if int(Umur) >= MIN_AGE and float(Penghasilan) >= MIN_SALARY:
#     print(Nama, "Eligible")
# else:
#     print(Nama, "Not eligible")
    

# x = [ x for x in range(1, 11) if x % 4 == 0 ]
# print(x)

Nama = input("Nama: ").upper()
Umur = input("Umur: ")
Penghasilan = input("Penghasilan: ")
MIN_AGE = 21
MIN_SALARY = 3_000_000
B_SALARY = 8_000_000

if int(Umur) < MIN_AGE:
    decision = "is not eligible by age"
elif int(Penghasilan) >= B_SALARY:
    decision = "is eligible"
elif int(Penghasilan) >= MIN_SALARY:
    decision = "is manual review"
else:
    decision = "is not eligible by income"

print(Nama, decision)