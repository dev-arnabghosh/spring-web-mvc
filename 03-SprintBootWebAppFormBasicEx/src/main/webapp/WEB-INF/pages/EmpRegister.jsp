<html>
	<head>
		<title>Registration Form</title>
	</head>
	<body>
		<pre>			
			<h2>Register</h2>
			<form action="register" method="GET">
				ID:   <input type="text" name="empId">
				NAME: <input type="text" name="empName">
				SAL:  <input type="text" name="empSal">
				PWD:  <input type="password" name="empPwd">
				DEPT: <select name="empDept">
						<option value="DEV">Developer</option>
						<option value="QA">Quality Analyst</option>
						<option value="BA">Business Analyst</option>
					  </select>
				ADDR: <textarea name="empAddr"></textarea>
				<input type="submit" value="SUBMIT">
			</form>
		</pre>
	</body>
</html>