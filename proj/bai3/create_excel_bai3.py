from pathlib import Path
from openpyxl import Workbook

path = Path(r"d:/ki2nam4/Tester/buoi9/proj/bai3/src/test/resources/testdata/login_data.xlsx")
path.parent.mkdir(parents=True, exist_ok=True)

wb = Workbook()

smoke = wb.active
smoke.title = "SmokeCases"
smoke.append(["username", "password", "expected_url", "description"])
smoke.append(["standard_user", "secret_sauce", "inventory", "Đăng nhập chuẩn 1"])
smoke.append(["problem_user", "secret_sauce", "inventory", "Đăng nhập chuẩn 2"])
smoke.append(["visual_user", "secret_sauce", "inventory", "Đăng nhập chuẩn 3"])

negative = wb.create_sheet("NegativeCases")
negative.append(["username", "password", "expected_error", "description"])
negative.append(["locked_out_user", "secret_sauce", "locked out", "User bị khóa"])
negative.append(["standard_user", "wrongpass", "do not match", "Sai mật khẩu"])
negative.append(["", "secret_sauce", "username is required", "Username rỗng"])
negative.append(["standard_user", "", "password is required", "Password rỗng"])
negative.append(["unknown_user", "secret_sauce", "do not match", "User không tồn tại"])

boundary = wb.create_sheet("BoundaryCases")
boundary.append(["username", "password", "expected_error", "description"])
boundary.append(["a" * 120, "secret_sauce", "do not match", "Username rất dài"])
boundary.append(["standard_user", "x" * 120, "do not match", "Password rất dài"])
boundary.append(["<script>alert(1)</script>", "secret_sauce", "do not match", "Ký tự đặc biệt/XSS"])
boundary.append(["' OR '1'='1", "secret_sauce", "do not match", "SQL pattern"])

wb.save(path)
print(f"CREATED: {path}")
