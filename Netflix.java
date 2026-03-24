class Netflix{
	
	String webSeriess[]=new String[18];
	int index;
	
	public boolean getWebSeries(String webseries){
		boolean getWebSeries=false;
		if(webseries!=null&&!webseries.isEmpty()){
		webSeriess[index]=webseries;
		index++;
		getWebSeries=true;
		}
		else{
			System.out.println(webseries+"invaled");
		}
		return getWebSeries;
		
	}
	public void getPrintingWebSeries(){
		for (String webSeries:webSeriess){
			System.out.println("webseries name is :"+webSeries);
		}
	}
		
		
	

}