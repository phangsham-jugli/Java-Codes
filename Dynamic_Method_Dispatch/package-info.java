package Dynamic_Method_Dispatch;
class Phone{
	public void Greet() {
		System.out.println("this Nokia");
	}
	public void Name() {
		System.out.println("my name is java");
	}
}
class Smartphone extends Phone{
	public void Name() {
		System.out.println("samtesung");
	}
}
class MethodOverRide{
	public static void main(String[]args) {
		Phone obj=new Smartphone();//here phone is refrence and smartphone is the new one
		obj.Greet();
		
	}
	
}