$(document).ready(function() {
        $("#loadbtn").click(function(){
            $.getJSON('student.json', function(data){
                console.log("Student records data:- ", data);
            });
        });
});

