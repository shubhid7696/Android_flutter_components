    int x = 0;
    for ( double i= 0.0; i<=510.0; i+=0.01){
      double mul = AppSizeConfig.blockSizeVertical * roundDouble(i,2);
      if(mul.toInt() == x) {
//        ALog.d(roundDouble(i,2).toString() + " px ===>  $x", mul.toString());
        ALog.d("static double px$x;", "  px$x = (AppSizeConfig.blockSizeVertical * $mul);");
        x+=1;
        if(x>2000){
          break;
        }
      }
    }
