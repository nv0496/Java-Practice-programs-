class TravelComputation{
 public static void main(String[]args){
  String name="Eric";
  String fromCity="Chennai",viacity="Velore",tocity="Bangalore";
  double distanceFromToVia=15.6;
  int timeFromToVia=4*60+4;
  double distanceViaToFinalCity=211.8;
  int timeViaToFinalCity=4*60+25;
  double totalDistance=distanceFromToVia+distanceViaToFinalCity;
  int totalTime=timeFromToVia+timeViaToFinalCity;
  System.out.println(" The total distance travelled by"+ name +" from"+ fromCity +" to"+ tocity +" via"+ viacity +"is"+ totalDistance +" km and"+ " the Total Time taken is"+ totalTime+" minutes");}}