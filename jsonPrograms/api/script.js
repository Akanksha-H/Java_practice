/*function loadUsersviaJS() { 
  fetch('https://jsonplaceholder.typicode.com/users', {
    method: 'GET'
  })
  .then(response => {
    return response.json()
  })
  .then(data => {
    console.log('data', data);
    let output = "";
    data.forEach(user => {
      output += `
        <tr>
          <td>${user.name}</td>
          <td>${user.email}</td>
          <td>${user.address.city}</td>
          <td>${user.address.geo.lat}</td>
          <td>${user.address.geo.lng}</td>
          <td>${user.phone}</td>
          <td>${user.website}</td>
        </tr>
      `
    });
    document.getElementById("userTable").innerHTML = output;
  })
  .catch(error => {
    console.error(error);
  })
}*/

$("#jqBtn").click(function() {
  $.ajax({
    url: 'https://jsonplaceholder.typicode.com/users',
    method: 'GET',
    success: function (data) {
      let output = "";
      data.forEach(user => {
        output += `
          <tr>
            <td>${user.name}</td>
            <td>${user.email}</td>
            <td>${user.address.city}</td>
            <td>${user.address.geo.lat}</td>
            <td>${user.address.geo.lng}</td>
            <td>${user.phone}</td>
            <td>${user.website}</td>
          </tr>
        `
      });
      $("#userTable").html(output);
    },
    error: function (error) {
      console.error(error);
    }
  });
})