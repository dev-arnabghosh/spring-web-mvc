<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<html>
	<head>
		<title>Display USER</title>
	</head>
	<body>
		<h2>Welcome to APP!</h2>
		<p>
			Id: ${obj.userId} <br/>
			Name: ${obj.userName} <br/>
			Role: ${obj.userRole} <br/>
			Full Data: ${obj}
		</p>
		<h2>Without JSTL</h2>		
		<p>			
			All User Data: ${listObj}
		</p>
		<h2>With JSTL</h2>	
		<table border="1">
			<thead>			
				<caption>All User Data</caption>	
				<tr>
					<th>ID</th>
					<th>NAME</th>
					<th>ROLE</th>
				</tr>
			</thead>
			<tbody>
				<c:forEach var="ob" items="${listObj}">
					<tr>
						<td>${ob.userId}</td>
						<td>${ob.userName}</td>
						<td>${ob.userRole}</td>
					</tr>
				</c:forEach>
			</tbody>
		</table>
	</body>
</html>