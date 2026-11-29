package com.revised.override2;

public class Bank 
{
	public double getInterestRate()
	{
		return 5.0;
	}
}

//Rules ...
/*
 * 1. Method Name Should Be Same..
 * 2. Type Order And Number Args Should Be Same..
 * 3. ReturnType Should Be Same --> Except Covarient.
 * 4. AccessModifiers --> Should be Same Or Widen( public --> Public,
 * 	  protected --> protected, public .) ..or Not reduced..
 * 5. Exception.
 * 6. Private Methods Cannot be Override.
 * 
 */
class SBI extends Bank
{
	@Override
	public double getInterestRate()
	{
		return 6.5;
	}
}

class HDFC extends Bank
{
	@Override
	public double getInterestRate()
	{
		return 7.0;
	}
}

class ICIC extends Bank
{
	@Override
	public double getInterestRate()
	{
		return 6.0;
	}
}