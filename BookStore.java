import java.util.*;
class BookStore{
	int defaultId1=1220;
	int defaultId2=1229;
	int defaultPassword1=3445;
	int defaultPassword2=3449;
	String bookName,bookGenre, bookAuthor;
	int bookId,bookQuantity;
	double shipping=50;
	double bookPrice;
	Scanner sc=new Scanner(System.in); 
	static{
		System.out.println();
		System.out.println("**********************Welcome To Book Store***********************");
	}
	void storedStock(BookStore[] book){
		//All the books in the store are stored here...
	book[0].bookId=1;
	book[0].bookQuantity=87;
	book[0].bookName="Sherlock Holmes";
	book[0].bookGenre="Mystery";
	book[0].bookAuthor="Arthur Conan Doyle";
	book[0].bookPrice=370;
	book[1].bookId=2;
	book[1].bookQuantity=66;
	book[1].bookName="The Underground Railroad";
	book[1].bookGenre="Fiction";
	book[1].bookAuthor="Colson Whitehead";
	book[1].bookPrice=190;
	book[2].bookId=3;
	book[2].bookQuantity=39;
	book[2].bookName="City of Spells";
	book[2].bookGenre="Fantasy";
	book[2].bookAuthor="Alexandra Christo";
	book[2].bookPrice=210;
	book[3].bookId=4;
	book[3].bookQuantity=30;
	book[3].bookName="Harlem Shuffle";
	book[3].bookGenre="Mystery";
	book[3].bookAuthor="Colson Whitehead";
	book[3].bookPrice=299;
	book[4].bookId=5;
	book[4].bookQuantity=32;
	book[4].bookName="The Queen of Nothing";
	book[4].bookGenre="Fantasy";
	book[4].bookAuthor="Holly Black";
	book[4].bookPrice=150;
	book[5].bookId=6;
	book[5].bookQuantity=40;
	book[5].bookName="Shivaji: The Great Maratha";
	book[5].bookGenre="History";
	book[5].bookAuthor="Ranjit Desai";
	book[5].bookPrice=300;
	book[6].bookId=7;
	book[6].bookQuantity=100;
	book[6].bookName="In Into the Crooked Place";
	book[6].bookGenre="Mystery";
	book[6].bookAuthor="Alexandra Christo";
	book[6].bookPrice=289;
}
	void adminPage(BookStore book[]){// Here is the method for login page for the Admin
		System.out.println();
		System.out.println("Enter your Id");
		int adminId=sc.nextInt();
		System.out.println();
		if(adminId==defaultId1||adminId==defaultId2){
			password(book);// If the Admin ID matches the default ID it asks for password by calling the password method.
		}
		else{
			System.out.println("User Not Found");
			adminPage(book);
			// The login method is called again if any of the above conditions does not match...
		}
	}
	void password(BookStore book[]){
			System.out.println("Please enter your Password");
			int adminPassword=sc.nextInt();
			System.out.println();
			if(adminPassword==defaultPassword1||adminPassword==defaultPassword2){
				adminUse(book);
			}
			else{
				System.out.println("Incorrect Password");
				System.out.println();
				password(book);
			}
	}
void adminUse(BookStore book[]){
		System.out.println("Enter Value to Select");
		System.out.println("1.) Check Stock \n2.) Update Stock \n3.) Exit");// Shows option to choose from for the admin 
		int adminselect=sc.nextInt();
		System.out.println();
		if(adminselect==1||adminselect==2||adminselect==3){
		switch(adminselect){
			case 1: checkStock(book);break;
			case 2: updateStock(book);break;
			case 3: System.exit(0);break;// Takes an exit from the code directly
		}
	}
	else{
			System.out.println("Enter Valid Input");
			adminUse(book);
}
}

	void checkStock(BookStore book[]){
		System.out.println("Enter Value to Select");
		System.out.println("1.) Display Whole Stock \n2.) Display Searched Book ID Stock \n3.) Back \n4.) Exit");
		int select=sc.nextInt();
		System.out.println();
			if(select==1||select==2||select==3||select==4){
		switch(select){
			case 1: displayFull(book);break;// This methods displays the whole stock availabel with the admin
			case 2: displaySearched(book);break;// This method aks for the book d to be searched and the displays it if found
			case 3: adminUse(book);break;//Goes back to previously called method.
			case 4: exit();break;
		}
			}
			else{
			System.out.println("Enter Valid Input");
			checkStock(book);
		}
	}
	void displayFull(BookStore[] book){
		storedStock(book);
		for(int i=0;i<book.length;i++){
System.out.println(" Book Id:       "+book[i].bookId);
System.out.println(" Book Name:     "+book[i].bookName);
System.out.println(" Book Author:   "+book[i].bookAuthor);
System.out.println(" Book Genre:    "+book[i].bookGenre);
System.out.println(" Book Quantity: "+book[i].bookQuantity);
System.out.println(" Book Price   : "+book[i].bookPrice);
System.out.println();
System.out.println();
		}
		checkStock(book);
	}
	void display(BookStore[] book,int s){
		storedStock(book);
System.out.println(" Book ID:      "+book[s].bookId);
System.out.println(" Book Name:    "+book[s].bookName);
System.out.println(" Book Author:  "+book[s].bookAuthor);
System.out.println(" Book Genre:   "+book[s].bookGenre);
System.out.println(" MRP:          "+book[s].bookPrice);
}
	void displaySearched(BookStore[] book){
		storedStock(book);
		boolean flag=false;
		System.out.println("Enter Book Id You Want to Search");
		int search=sc.nextInt();
		System.out.println();
		for(int i=0;i<book.length;i++){
		if(search==book[i].bookId){
			int k=i;
			display(book,k);
			flag=false;
			break;
		}
		else{
			flag=true;
		}
		}
		if(flag){
			System.out.println("Book Not Found");
			System.out.println();
		}
		checkStock(book);
		}
	void updateStock(BookStore book[]){
		System.out.println("Enter value to select");
		System.out.println("1.) Add new stock");
		System.out.println("2.) Add Quantity");
		System.out.println("3.) Back");
		int uselect=sc.nextInt();
		System.out.println();
		switch(uselect){
			case 1: newAdd(book);break;// Adds a whole new book
			case 2: addQuantity(book);break;// ony adds quantity to the existing cost
			case 3: adminUse(book);break;
		}
	}
	void newAdd(BookStore book[]){
		storedStock(book);
		System.out.println("Enter Book ID");
		book[7].bookId=sc.nextInt();
		sc.nextLine();
		System.out.println();
		System.out.println("Enter Book Name");
		book[7].bookName=sc.nextLine();
		System.out.println();
		System.out.println("Enter Author's Name");
		book[7].bookAuthor=sc.nextLine();
		System.out.println();
		System.out.println("Enter Book Genre");
		book[7].bookGenre=sc.nextLine();
		System.out.println();
		System.out.println("Enter Book Quantity");
		book[7].bookQuantity=sc.nextInt();
		System.out.println();
		System.out.println("Enter Book Price");
		book[7].bookPrice=sc.nextDouble();
		System.out.println();
		System.out.println("Book Added Sucessfully");
		System.out.println();
		adminUse(book);
	}
	void addQuantity(BookStore book[]){
		boolean flag=false;
		System.out.println("Enter id of book you want to add");
		int add=sc.nextInt();
		System.out.println();
		for(int i=0;i<book.length;i++){
		if(add==book[i].bookId){
			System.out.println("Enter quantity you want to add");
			int add1=sc.nextInt();
			System.out.println();
		    book[i].bookQuantity=book[i].bookQuantity+add1;
			System.out.println(" Quantity:     "+book[i].bookQuantity);
			display(book,i);
			System.out.println();
			System.out.println("Quantity updated successfully");
			System.out.println();
			flag=false;
			updateStock(book);
			break;
		}
		else{
		flag=true;
		}
		}
		if(flag){
			System.out.println("Book Not Found");
			System.out.println();
			addQuantity(book);
		}
	}
	void exit(){
		
	}
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		BookStore b=new BookStore();
		Customer c=new Customer();
		BookStore book[]=new BookStore[8];
		for(int i=0;i<book.length;i++){
			book[i]=new BookStore(); 
		}
		b.storedStock(book);
		System.out.println("Enter Value to Select");
		System.out.println("1.) Admin Login");
		System.out.println("2.) Customer Login");
		System.out.println("3.) Exit");
		int select=sc.nextInt();
		boolean flag=true;
		do{
			if(select==1||select==2||select==3){
				flag=false;
				switch(select){
					case 1:System.out.println("**********************Welcome To Admin Page***********************"); 
					b.adminPage(book);break;//Admin method called over here.
					case 2: c.customerwelcome(book);break;//Customer method called over here.
					case 3: System.exit(0);break; // Exit program
				}
			}
			else{
				System.out.println("Enter Valid Input");
			}
		}while(flag); 
	}
}
class Customer extends BookStore{
	String mailId1="shreya123@gmail.com", mailId2="giashah9@yahoo.com", mailId3;
	int password1 =1200, password2=3410, password3;
	double discountprice;
	String coupon="READ10";
	void display(BookStore[] book,int s){
		storedStock(book);
		if(book[s].bookGenre!=null){
System.out.println(" Book ID:      "+book[s].bookId);
System.out.println(" Book Name:    "+book[s].bookName);
System.out.println(" Book Author:  "+book[s].bookAuthor);
System.out.println(" Book Genre:   "+book[s].bookGenre);
System.out.println(" MRP:          "+book[s].bookPrice);
        }
}
void customerwelcome(BookStore book[]){
	System.out.println();
	System.out.println("**********************Welcome To Customer Page***********************");
	System.out.println();
	System.out.println("Enter value to select");
	System.out.println("1.)Already a User(Log In) \n2.)New User(Sign Up)");
	int select=sc.nextInt();
	System.out.println();
	switch(select){
case 1: logIn(book);break;// If existing user he/she has to log in (enter the previously set id and password)
case 2: signUp(book);break;//If new user then he/she has to set his/her id and password
default: System.out.println("Invalid Input");
	customerwelcome(book);
}
}
void logIn(BookStore book[]){
System.out.println("Enter your Mail Id");
String mail=sc.next();
if(mail.equals(mailId1)||mail.equals(mailId2)){
	System.out.println();
	System.out.println("Enter your password");
	int password=sc.nextInt();
	if(password==password1||password==password2){// If the Admin ID matches the default ID it asks for password by calling the password method.
		System.out.println();
		System.out.println("Log In successful");
		System.out.println();
		customerPage(book);
	}
	else{
		System.out.println("Incorrect Password...Try Again");
		logIn(book);
	}
}
else{
	System.out.println("Mail Id not Found");
	System.out.println();
	logIn(book);
}
}
void signUp(BookStore book[]){
	boolean resume=false;
System.out.println("Enter your Mail Id");
String mailId3=sc.next();
for(int i=0;i<mailId3.length();i++){
if(mailId3.charAt(i)=='@'){
	System.out.println();
	System.out.println("Set Password(Only 4 digit number accepted)");
	int password3=sc.nextInt();
	if(password3>=1000&&password3<=9999){
		System.out.println();
		System.out.println("Confirm Password");//Asked to confirm the password set by the user
		int cpassword=sc.nextInt();
		if(cpassword==password3){
		System.out.println();
		System.out.println("Sign In Successfull");
		System.out.println();
		resume=false;
		customerPage(book);
		break;
		}
		else{
			System.out.println("Confirm Password & Password should match");
			resume=true;
			break;
		}
	}
	else{
		resume=true;
		break;
	}
}
else{
	resume=true;
}
}
if(resume){
	System.out.println();
	System.out.println("Invalid Input...Enter Again");
	System.out.println();
	signUp(book);
}
}
void customerPage(BookStore book[]){
	System.out.println("Enter value to select");
	System.out.println("1.) Display All Available Books \n2.) Search for Books\n3.) Exit");
	int select=sc.nextInt();
	switch(select){
	case 1:for(int i=0;i<book.length;i++)
	{
		int s=i;
		this.display(book,s);
		System.out.println();
		System.out.println();
	}
	buy(book);
	break;
	case 2:searchBook(book);break;
	case 3:System.exit(0);break; // Exit program
	default: System.out.println("Invalid Input");
	customerPage(book); 
	}
}
void searchBook(BookStore book[]){
	System.out.println();
	System.out.println(" Search By...");
	System.out.println();
System.out.println("1.) Author \n2.) Genre \n3.) Back");//Searching can be done by selecting the author or genre of choice.
int select=sc.nextInt();
System.out.println();
switch(select){
case 1: availableAuthors(book);break;
case 2: availableGenre(book);break;
case 3: customerPage(book);break;
default:System.out.println("Invalid Input");
    searchBook(book); 
}
} 
void availableAuthors(BookStore book[]){// Shows all the authors whose books are available
	System.out.println();
	System.out.println(" Here are our Available Authors");
	System.out.println("1.) Arthur Conan Doyle \n2.) Colson Whitehead\n3.) Alexandra Christo \n4.) Holly Black \n5.) Ranjit Desai \n6.) Back");
	int select=sc.nextInt();
	System.out.println();
	System.out.println();
	switch(select){//All individual methods for the specific author name are called over here..
	case 1:getAcd(book);break;
	case 2:getCw(book);break;
	case 3:getAc(book);break;
	case 4:getHb(book);break;
	case 5:getRd(book);break;
	case 6:searchBook(book);break;
	default:System.out.println("Invalid Input");
    availableAuthors(book);
	}
}
void getAcd(BookStore book[]){//Method for Author 1
	String aName="Arthur Conan Doyle";
	System.out.println();
	System.out.println(" Here are the books by "+aName);
	System.out.println();
	for(int i=0;i<book.length;i++){
		if(aName.equals(book[i].bookAuthor)){
			int s=i;
				this.display(book,s);
				System.out.println();
		}
	}
	buy(book);
}
void getCw(BookStore book[]){//Method for Author 2
	String aName="Colson Whitehead";
	System.out.println();
	System.out.println(" Here are the books by "+aName);
	System.out.println();
	for(int i=0;i<book.length;i++){
		if(aName.equals(book[i].bookAuthor)){
			int s=i;
			this.display(book,s);
			System.out.println();
		}
	}
		buy(book);
}
void getAc(BookStore book[]){//Method for Author 3
	String aName="Alexandra Christo";
	System.out.println();
	System.out.println(" Here are the books by "+aName);
	System.out.println();
	for(int i=0;i<book.length;i++){
		if(aName.equals(book[i].bookAuthor)){
			System.out.println();
			int s=i;
			this.display(book,s);
			System.out.println();
		}
	}
		buy(book);
}
void getHb(BookStore book[]){//Method for Author 5
	String aName="Holly Black";
	System.out.println();
	System.out.println(" Here are the books by "+aName);
	System.out.println();
	for(int i=0;i<book.length;i++){
		if(aName.equals(book[i].bookAuthor)){
			int s=i;
			this.display(book,s);
			System.out.println();
		}
	}
		buy(book);
}
void getRd(BookStore book[]){//Method for Author 6
	String aName="Ranjit Desai";
	System.out.println();
	System.out.println(" Here are the books by "+aName);
	System.out.println();
	for(int i=0;i<book.length;i++){
		if(aName.equals(book[i].bookAuthor)){
			int s=i;
			this.display(book,s);
			System.out.println();
		}
	}
		buy(book);
}
void availableGenre(BookStore book[]){// Shows all the types of genre that are available
System.out.println(" Here are the Available Genre's");
	System.out.println("1.)Mystery \n2.)Fiction \n3.)Fantasy \n4.)History \n5.)Back");
	int select=sc.nextInt();
	switch(select){
		//All individual methods for the specific genre are called over here..
	case 1:getMystery(book);break;
	case 2:getFiction(book);break;
	case 3:getFantasy(book);break;
	case 4:getHistory(book);break;
	case 5:searchBook(book);break;
	default:System.out.println("Invalid Input");
    availableAuthors(book);
	}
}
void getFiction(BookStore book[]){//Method for genre 1
	String bgenre="Fiction";
	System.out.println();
	System.out.println(" Here are the available options for "+bgenre);
	System.out.println();
	for(int i=0;i<book.length;i++){
		if(bgenre.equals(book[i].bookGenre)){
			int s=i;
			this.display(book,s);
			System.out.println();
		}
	}
		buy(book);
}
void getMystery(BookStore book[]){//Method for genre 2
	String bgenre="Mystery";
	System.out.println();
	System.out.println(" Here are the available options for "+bgenre);
	System.out.println();
	for(int i=0;i<book.length;i++){
		if(bgenre.equals(book[i].bookGenre)){
			int s=i;
			this.display(book,s);
			System.out.println();
		}
	}
		buy(book);
}
void getFantasy(BookStore book[]){//Method for genre 3
	String bgenre="Fantasy";
	System.out.println();
	System.out.println(" Here are the available options for "+bgenre);
	System.out.println();
	for(int i=0;i<book.length;i++){
		if(bgenre.equals(book[i].bookGenre)){
			int s=i;
			this.display(book,s);
			System.out.println();
		}
	}
		buy(book);
}
void getHistory(BookStore book[]){//Method for genre 4
	String bgenre="History";
	System.out.println();
	System.out.println(" Here are the available options for "+bgenre);
	System.out.println();
	for(int i=0;i<book.length;i++){
		if(bgenre.equals(book[i].bookGenre)){
			int s=i;
			this.display(book,s);
		}
	}
		buy(book);
}
void buy(BookStore book[]){
	System.out.println("Enter value to select");
	System.out.println("1.) Proceed to Buy \n2.) Browse More");
	int select=sc.nextInt();
	System.out.println();
	switch(select){
		case 1:quantity(book);break;
		case 2:customerPage(book);break;
	}
}
void quantity(BookStore book[]){//Method asks for the quantity of the book to be purchased... 
	boolean start=false;
	boolean accept=false;
	System.out.println("Enter Id of the book you want to purchase");
	int id=sc.nextInt();
	System.out.println();
	for(int i=0;i<book.length;i++){
		if(id==book[i].bookId){
			start =false;
			break;
		}
		else{
			start=true;
		}
	}
	if(start){
		System.out.println("Book ID not Found");
		System.out.println();
		System.out.println("Enter Correct Book ID");
		System.out.println();
		quantity(book);
	}
	System.out.println("Enter Quantity");
	int qty=sc.nextInt();
	System.out.println();
	System.out.println("Enter value to select");
	System.out.println("Do you have any Coupon Code");
	System.out.println("1.) Yes \n2.) No");
	int cc=sc.nextInt();
	System.out.println();
	switch(cc){
		case 1:System.out.println("Enter your Coupon Code");//If the user has coupon code then he/she will get flat 10% discount
		String code=sc.next();
		System.out.println("Enter value to select");
		if(code.equals(coupon)){
			accept=true;
		discountprice=book[id-1].bookPrice-(book[id-1].bookPrice*(0.1));break;
		}
		else{
			System.out.println("Coupon not Found");
			discountprice=book[id-1].bookPrice;
		}
		case 2:discountprice=book[id-1].bookPrice;break;
	}
	System.out.println();
	//Bill Displaying process starts fron here
	System.out.println("*********************YOUR BILL*********************");
	System.out.println();
	for(int i=0;i<book.length;i++){
		if(id==book[i].bookId){
			int g=i;
			this.display(book,g);
			System.out.println();
			System.out.println(" Quantity:        "+qty);
			if(accept){
			System.out.println(" Discount on MRP: "+((book[i].bookPrice*(0.1))));
			}
			System.out.println(" Shipping Fee:    "+shipping);
			System.out.println(" Total Price:     "+((qty*discountprice)+shipping));
			System.out.println();
			System.out.println("*****************THANK YOU FOR SHOPPING*****************\n*****************DO VISIT US AGAIN*********************" );
			System.exit(0);
		}
	}
}
}