<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!--To use web MVC Form tag library we have to use this below directive  -->
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<h3>Student Registration Form</h3>
	
	<font color='green'>${msg}</font>

	<form:form action="save " modelAttribute="student" method="POST"> <!-- action will represent which method we want to call when this form is submitted and i the model attribute we sue the student it means it will call the student      -->

		<table>

			<tr>
				<td>Name</td>
				<td><form:input path="name" /></td>
			</tr>
			
			<tr>
			    <td>Email: </td>
				<td><form:input path="email"/> </td>
			</tr>
			
			<tr>
			    <td>Gender: </td>
 				<td>
				   <form:radiobutton path="gender" value="male"/>Male
				   <form:radiobutton path="gender" value="female"/>Fe-Male
				</td>
			</tr>
			
			<tr>
			    <td>Course: </td>
				<td>
				    <form:select path="course">
				    <form:option value="">-Select-</form:option>
				    <form:options items="${courses}"/>
				    
				    </form:select>
				</td>
			</tr>
			
			<tr>
			    <td>Timings: </td>
				<td>
				
				<form:checkboxes items="${timings}" path="timings"/>
								    
				</td>
			</tr>
			
			<tr>
			    <td></td>
				<td>
				   
				   <input type="submit" value="save" />
								    
				</td>
			</tr>


		</table>

	</form:form>
	
	<!--  now below we make a hyper link to retrieve the data   -->

<a href="viewStudents">View Students</a>



</body>
</html>