package test;

import static org.junit.Assert.*;

import org.junit.Assert;
import org.junit.Test;

import salables.*;


/**
 * JUnit test class that tests properties/methods of SalableProduct and all classes that inherit from it
 */
public class SalableProductTest
{

	@Test
	/**
	 * this tests that the overidden compareTo() method from the Comparable interface functions correctly
	 */
	public void testCompare()
	{
		Armor armor = new Armor("a", "", 1, 1, 1);
		Health health = new Health("h", "", 1, 1, 1);
		Weapon weapon = new Weapon("w", "", 1, 1, 1);
		Armor armor2 = new Armor("a", "", 1, 1, 1);
		Health health2 = new Health("h", "", 1, 1, 1);
		Weapon weapon2 = new Weapon("w", "", 1, 1, 1);
		Assert.assertEquals(0, armor.compareTo(armor2));	// return val of 0 means they are the same when compared
		Assert.assertEquals(0, health.compareTo(health2));
		Assert.assertEquals(0, weapon.compareTo(weapon2));
		Assert.assertFalse(0 == weapon.compareTo(armor2));	// return val that isnt 0 means they are different when compared
		Assert.assertFalse(0 == armor.compareTo(health2));
		Assert.assertFalse(0 == health.compareTo(weapon2));
	}
	
	@Test
	/**
	 * this tests that the names set using the SalableProduct constructor functions correctly
	 */
	public void testName()
	{
		Armor armor = new Armor("a", "", 1, 1, 1);
		Health health = new Health("h", "", 1, 1, 1);
		Weapon weapon = new Weapon("w", "", 1, 1, 1);
		Assert.assertEquals("a", armor.getName());
		Assert.assertEquals("h", health.getName());
		Assert.assertEquals("w", weapon.getName());
	}
	
	@Test
	/**
	 * this tests that the descriptions set using the SalableProduct constructor functions correctly
	 */
	public void testDescription()
	{
		Armor armor = new Armor("", "a", 1, 1, 1);
		Health health = new Health("", "h", 1, 1, 1);
		Weapon weapon = new Weapon("", "w", 1, 1, 1);
		Assert.assertEquals("a", armor.getDescription());
		Assert.assertEquals("h", health.getDescription());
		Assert.assertEquals("w", weapon.getDescription());
	}
	
	@Test
	/**
	 * this tests that the price set using the SalableProduct constructor functions correctly
	 */
	public void testPrice()
	{
		Armor armor = new Armor("", "", 22, 1, 1);
		Health health = new Health("", "", 22, 1, 1);
		Weapon weapon = new Weapon("", "", 22, 1, 1);
		Assert.assertTrue(22 == armor.getPrice());
		Assert.assertTrue(22 == health.getPrice());
		Assert.assertTrue(22 == weapon.getPrice());
	}
	
	@Test
	/**
	 * this tests that the quantities set using the SalableProduct constructor functions correctly
	 */
	public void testQuantity()
	{
		Armor armor = new Armor("", "", 1, 15, 1);
		Health health = new Health("", "", 1, 15, 1);
		Weapon weapon = new Weapon("", "", 1, 15, 1);
		Assert.assertTrue(15 == armor.getQuantity());
		Assert.assertTrue(15 == health.getQuantity());
		Assert.assertTrue(15 == weapon.getQuantity());
	}

}
