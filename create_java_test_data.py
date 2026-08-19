import os
import openpyxl

def generate_excel():
    resources_dir = os.path.join(os.path.dirname(os.path.abspath(__file__)), "src", "test", "resources", "testdata")
    os.makedirs(resources_dir, exist_ok=True)
    file_path = os.path.join(resources_dir, "testdata.xlsx")

    wb = openpyxl.Workbook()

    # 1. LoginData Sheet
    ws_login = wb.create_sheet(title="LoginData")
    ws_login.append(["Scenario", "Email", "Password", "ExpectedResult"])
    ws_login.append(["Valid Login", "ahsanmehmood7854@gmail.com", "Selenium123!", "Success"])
    ws_login.append(["Invalid Password", "ahsanmehmood7854@gmail.com", "WrongPassword999", "Failure"])
    ws_login.append(["Invalid Email", "invalid_user_ninja_999@yahoo.com", "Selenium123!", "Failure"])
    ws_login.append(["Empty Fields", "", "", "Failure"])

    # 2. RegisterData Sheet
    ws_reg = wb.create_sheet(title="RegisterData")
    ws_reg.append(["FirstName", "LastName", "Telephone", "Password", "Subscribe"])
    ws_reg.append(["Ahsan", "Mehmood", "03001234567", "Selenium123!", "Yes"])
    ws_reg.append(["Demo", "Tester", "03119876543", "Pass12345!", "No"])

    # 3. SearchData Sheet
    ws_search = wb.create_sheet(title="SearchData")
    ws_search.append(["SearchKeyword", "ExpectedProduct", "ExpectedResult"])
    ws_search.append(["MacBook", "MacBook", "Found"])
    ws_search.append(["iPhone", "iPhone", "Found"])
    ws_search.append(["Canon", "Canon EOS 5D", "Found"])
    ws_search.append(["NonExistentItem999", "", "NotFound"])

    # Remove default 'Sheet'
    if "Sheet" in wb.sheetnames:
        wb.remove(wb["Sheet"])

    wb.save(file_path)
    print(f"Java testdata.xlsx created successfully at: {file_path}")

if __name__ == "__main__":
    generate_excel()
