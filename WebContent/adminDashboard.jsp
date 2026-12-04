            <tbody>
                <% 
                    List<TimeLog> logs = (List<TimeLog>) request.getAttribute("allLogs");
                    List<User> users = (List<User>) request.getAttribute("allUsers");
                    
                    if (logs != null && !logs.isEmpty()) {
                        for (TimeLog log : logs) {
                            String empName = "Unknown";
                            
                            // Find the matching user name
                            if (users != null) {
                                for (User u : users) {
                                    if (u.getId() == log.getUserId()) {
                                        empName = u.getName();
                                        break;
                                    }
                                }
                            }
                %>
                            <tr>
                                <td><%= log.getId() %></td>
                                <td><%= empName %></td>
                                <td><%= log.getLogDate() %></td>
                                <td><%= log.getTask() %></td>
                                <td><%= log.getTotalHours() %> hrs</td>
                                <td><%= log.getDescription() %></td>
                            </tr>
                <% 
                        }
                    } else {
                %>
                        <tr><td colspan="6" style="text-align:center;">No time logs found in the database.</td></tr>
                <%  } %>
            </tbody>