const loadUsersviaAxios = async () => {
  try {
    const response = await axios.get('https://jsonplaceholder.typicode.com/users');
    const data = response.data;
    console.log('data', data);
    if(data.length) {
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
    }
  } catch(e) {
    console.error("Error fetching users...", e);
  }
};