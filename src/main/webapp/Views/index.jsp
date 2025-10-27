<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>

<!DOCTYPE html>
<html lang="en">

<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Document</title>
</head>

<body>
	<h2>-:Student Enquiry Form:-</h2>
	<form:form action="save" modelAttribute="student" method="POST">
		<table>
			<tr>
				<td>Name :</td>
				<td><form:input path="name" /></td>
			</tr>
			<tr>
				<td>Email :</td>
				<td><form:input path="email" /></td>
			</tr>
			<tr>
				<td>Gender :</td>
				<td><form:radiobutton path="gender" /> Male <form:radiobutton
						path="gender" /> Fe-male</td>
			</tr>
			<tr>
				<td>Course :</td>
				<td><form:select path="course">
						<form:option value="">-Select-</form:option>
						<form:option value="">Java</form:option>
						<form:option value="">DevOps</form:option>
						<form:option value="">Python</form:option>
						<form:option value="">Angular</form:option>
					</form:select></td>
			</tr>

			<tr>
				<td>Timings :</td>
				<td>
				<form:checkbox path="timings" value="Morning"/> Morning - 07:00 To 10:00
				<form:checkbox path="timings" value="Morning"/> Morning - 10:00 To 12:00
				<form:checkbox path="timings" value="Afternoon"/> Afternoon - 01:00 To 04:00
				<form:checkbox path="timings" value="Evening"/> Evening - 05:00 To 08:00
						
					</td>
			</tr>
			<tr>
				<td></td>
				<td><input type="submit" value="save" /></td>
			</tr>
		</table>
	</form:form>
	<h4 colour="green">${msg}</h4>


</body>

</html>