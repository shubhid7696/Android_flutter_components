<?php 
	// $localhost = "localhost";
	$con = mysqli_connect("localhost","id7656217_shubh_admin","shubh_admin","id7656217_love_astro");
	
	//checking for connection.
	if(!$con){
		echo "connection error";
	}

    //$zodiac = $_GET['zodiac'];
    //if($zidiac)
	$query = "SELECT * FROM `services` LIMIT 0,10";

	$result = mysqli_query($con,$query);

    while ($row = mysqli_fetch_assoc($result)){
    $json[] = $row;
    }
  	$json = json_encode($json,JSON_PRETTY_PRINT);
	//echo "<pre> ";
	echo $json;
	//print_r($res);
?>
