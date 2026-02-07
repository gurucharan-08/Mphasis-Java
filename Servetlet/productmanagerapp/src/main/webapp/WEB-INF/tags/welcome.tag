<%-- Declare attributes using the directive --%>
<%@tag description= "Welcome Tag" %>
<%@ attribute name="user" required="true" %>
<%@ attribute name="color" required="false" %>

<%-- Default color if not provided --%>
<div style="color: ${empty color ? 'black' : color}">
Welcome to the site, ${user}!
</div>