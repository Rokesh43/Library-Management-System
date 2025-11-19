class Note 
{
	int bid;
	String bname;
	double price;
	String author;
	
	public Note(int bid,String bname,double price,String author){
		this.bid=bid;
		this.bname=bname;
		this.price=price;
		this.author=author;
	}
	
	public void display(){
		System.out.println("Book id :"+bid);
		System.out.println("Book Name :"+bname);
		System.out.println("price :"+price);
		System.out.println("Author name :"+author);
		System.out.println("*****************************");
	}
	
}
