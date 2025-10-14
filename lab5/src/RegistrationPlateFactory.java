public class RegistrationPlateFactory {
    private static int counter = 0;
    private static String[] registrationPlates = {
            "LA05 XYZ", // London
            "NG58 JKL", // Nottingham
            "MA13 HYP", // Manchester
            "BX06 TUV", // Birmingham
            "CF67 QRS", // Cardiff
            "YS09 PQR", // Yorkshire
            "WD21 NML", // Exeter area (Western region)
            "KR16 FGH", // Northampton
            "SJ04 UVW", // Glasgow
            "LV22 ABC", // Liverpool
            "WX19 XYZ"  // Bristol
    };
//    private static String[] drivers = {
//            "Andrew",
//            "George",
//            "Harris",
//            "Magda",
//            "Sharj",
//            "Callum",
//            "Tyler",
//            "Abraar",
//            "Ali",
//            "Luka",
//            "Mike",
//    };
    public static RegistrationPlate getNextRegistrationPlate(){
        if (counter+1 < registrationPlates.length) {
            RegistrationPlate newPlate = new RegistrationPlate(registrationPlates[counter++]);
            return newPlate;
        }
        else {
            System.out.println("No more plates available");
            return null;
        }
    }
}
