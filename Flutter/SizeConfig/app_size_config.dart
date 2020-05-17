import 'package:flutter/widgets.dart';

class AppSizeConfig {
  static MediaQueryData _mediaQueryData;
  static double navigationBarHeight;
  static double statusBarHeight;
  static double screenWidth;
  static double screenHeight;
  static double imageHeight;
  static double blockSizeHorizontal;
  static double blockSizeVertical;
  static double safeAreaHorizontal;
  static double safeAreaVertical;
  static double safeBlockHorizontal;
  static double safeBlockVertical;

  static double textMultiplier;
  static double imageSizeMultiplier;


  static double px5;
  static double px7;
  static double px10;
  static double px15;
  static double px20;
  static double px30;
  static double px40;
  static double px50;
  static double px55;
  static double px60;
  static double px70;
  static double px100;
  static double px140;
  static double px150;
  static double px200;
  static double px250;
  static double px300;
  static double px500;
  static double px520;
  static double px550;

  static double font5px;
  static double font15px;
  static double font18px;
  static double font20px;
  static double font22px;
  static double font25px;
  static double font28px;
  static double font30px;
  static double font35px;
  static double font40px;


  void init(BoxConstraints constraints) {
//    _mediaQueryData = MediaQuery.of(context);
//    navigationBarHeight = _mediaQueryData.padding.bottom;
//    statusBarHeight = _mediaQueryData.padding.top;

    screenWidth = constraints.minWidth;
    screenHeight = constraints.maxHeight;

    blockSizeHorizontal = screenWidth / 100;
    blockSizeVertical = screenHeight / 100;

//    safeAreaHorizontal = _mediaQueryData.padding.left + _mediaQueryData.padding.right;
//    safeAreaVertical = _mediaQueryData.padding.top + _mediaQueryData.padding.bottom;
//    safeBlockHorizontal = (screenWidth - safeAreaHorizontal) / 100;
//    safeBlockVertical = (screenHeight - safeAreaVertical) / 100;

    textMultiplier = blockSizeVertical;
    imageSizeMultiplier = blockSizeHorizontal;

    px5    = (AppSizeConfig.blockSizeVertical * 0.455);
    px7    = (AppSizeConfig.blockSizeVertical * 0.755);
    px10   = (AppSizeConfig.blockSizeVertical * 1.455);
    px15   = (AppSizeConfig.blockSizeVertical * 2.11);
    px20   = (AppSizeConfig.blockSizeVertical * 2.935);
    px30   = (AppSizeConfig.blockSizeVertical * 4.22);
    px40   = (AppSizeConfig.blockSizeVertical * 5.625);
    px50   = (AppSizeConfig.blockSizeVertical * 7.06);
    px55   = (AppSizeConfig.blockSizeVertical * 7.77);
    px60   = (AppSizeConfig.blockSizeVertical * 8.48);
    px70   = (AppSizeConfig.blockSizeVertical * 9.9);
    px100  = (AppSizeConfig.blockSizeVertical * 14.11);
    px140  = (AppSizeConfig.blockSizeVertical * 19.69);
    px150  = (AppSizeConfig.blockSizeVertical * 21.11);
    px200  = (AppSizeConfig.blockSizeVertical * 28.11);
    px250  = (AppSizeConfig.blockSizeVertical * 35.18);
    px300  = (AppSizeConfig.blockSizeVertical * 42.19);
    px500  = (AppSizeConfig.blockSizeVertical * 70.25);
    px520  = (AppSizeConfig.blockSizeVertical * 72.99);
    px550  = (AppSizeConfig.blockSizeVertical * 77.25);

    // original xd size: 20; used in otp, forget password, reset password
    font5px  = (AppSizeConfig.textMultiplier * 0.5);
    font15px = (AppSizeConfig.textMultiplier * 1.5);
    font18px = (AppSizeConfig.textMultiplier * 2.0);
    font20px = (AppSizeConfig.textMultiplier * 2.81);
    font22px = (AppSizeConfig.textMultiplier * 3.1);
    font25px = (AppSizeConfig.textMultiplier * 3.5);
    font28px = (AppSizeConfig.textMultiplier * 4.0);
    font30px = (AppSizeConfig.textMultiplier * 4.5);
    font35px = (AppSizeConfig.textMultiplier * 5.5);
    font40px = (AppSizeConfig.textMultiplier * 6.5);


  }
}
