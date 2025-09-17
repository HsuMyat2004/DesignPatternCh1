package prac1;

public abstract class Duck { //==> can't create new Duck();
	
	FlyBehavior flyBehavior;
	QuackBehavior quackBehavior;
	
	public abstract void display();
	
	public void performFly() {
		flyBehavior.fly(); // "Hey flyBehavior, you do your job."
	}
	
	public void performQuack() {
		quackBehavior.quack();
	}
	
	public void swim() {
		System.out.println("All ducks float, even decoy");
	}
	
	public void setFlyBahavior(FlyBehavior fb) {
		flyBehavior = fb;
	}
}


// delegation → Duck does not do the work, it asks the behavior object to do it.