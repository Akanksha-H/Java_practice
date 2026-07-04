const createPost = async() => {
  try {
    const title = document.getElementById("title").value;
    const body = document.getElementById("body").value;
    const response = await axios.post("https://jsonplaceholder.typicode.com/posts", {
      title: title,
      body: body,
      userid: 1,
    });
    console.log("Post created successfully...", response.data);
  } catch(error) {
    console.error("Error creating post...", error);
  }
}

const updatePost = async() => {
  try {
    const id = 100;
    const title = "Updated Text";
    const body = "Updated Body";
    const response = await axios.put(`https://jsonplaceholder.typicode.com/posts/${id}`, {
      title: title,
      body: body,
      userid: 1,
    });
    console.log("Post updated successfully...", response.data);
  } catch(error) {
    console.error("Error updating post...", error);
  }
}

const deletePost = async() => {
    try{
        const id = 102;
        const title = "Delete text";
        const body = "Delete body";
        const response = await axios.delete('https://jsonplaceholder.typicode.com/posts/${id}');
        console.log("Post deleted----");
    } catch(error){
        console.error("Error deleting post----", error);
    }
    
}