import java.util.*;
class LibrarySystem 
{
	static Scanner sc=new Scanner (System.in);
	public static void main (String [] args){
		
		Note [] notes=new Note [10];
		int count=0;
		boolean add_notes;
		boolean flag=true;
		
		do
		{
			System.out.println("\t\t\t*****Library System*****");
			System.out.println("\t\t\t1.Add Book");
			System.out.println("\t\t\t2.Remove Book");
			System.out.println("\t\t\t3.Search Book");
			System.out.println("\t\t\t4.Sort book");
			System.out.println("\t\t\t5.Display all Book");
			System.out.println("\t\t\t6.Exit");
			System.out.print("Select here :");
			
			switch (sc.nextInt())
			{
			case 1->{
				if (count<notes.length)
				{
					System.out.print("Enter the book ID :");
				    int bid=sc.nextInt();
					System.out.print("Enter the book Name :");
					String bname=sc.nextLine();
					sc.nextLine();
					System.out.print("Enter the Price :");
					double price=sc.nextDouble();
					sc.nextLine();
					System.out.print("Enter the Author name :");
					String author=sc.nextLine();
					
					notes[count]=new Note(bid,bname,price,author);
					count++;
					
					System.out.print("Book is Added...");
					add_notes=true;
				}
				else{
					System.out.println("Store is Already full...");
				}
				
				
			}
			case 2->{
				if (count>0)
				{
					System.out.print("Enter the Remove Book ID :");
					int removeId=sc.nextInt();
					
					boolean foundBook=false;
					for (int i=0;i<count ;i++ )
					{
						if (notes[i].bid==removeId)
						{
							for (int j=0;j<count-1 ;j++ )
							{
								notes[j]=notes[j+1];
							}
							count--;
							System.out.println("Book Removed SuccessFully");
							foundBook=true;
						}
					}
					if (!foundBook)
					{
						System.out.println("Book is Not found...");
					}
				}
				else{
					System.out.println("Book is Not Added");
				}
			}
			case 3->{
				if (count>0)
				{
					System.out.print("Search the Book Id :");
					int searchBook=sc.nextInt();
					
					boolean searchFound=false;
					for (int i=0;i<count ;i++ )
					{
						if (notes[i].bid==searchBook)
						{
							System.out.println("Books found :");
							notes[i].display();
							searchFound=true;
						}
					}
					if (!searchFound)
					{
						System.out.println("Book is Not Found");
					}
				}
				else{
					System.out.println("Book is Not Added");
				}
			}
			case 4->{
				if (count>0)
				{
					for (int i=0;i<count-1 ;i++ )
					{
						for (int j=0;j<count-1 ;j++ )
						{
							if (notes[j].price>notes[j+1].price)
							{
								Note temp=notes[j];
								notes[j]=notes[j+1];
								notes[j+1]=temp;
							}
						}
					}
					System.out.println("Books Sorted sucessfully");
					for (int i=0;i<count ;i++ )
					{
						notes[i].display();
					}
				}
				else{
					System.out.println("Book is Not Added");
				}
			}
			case 5->{
				if (count>0)
				{
					for (int i=0;i<count ;i++ )
					{
						notes[i].display();
					}
					
				}
				else{
					System.out.println("Book is Not Added");
				}
			}
			case 6->{
				flag=false;
			}
			
			}
		}
		while (flag);
	}
}
