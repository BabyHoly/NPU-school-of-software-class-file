import  java.io.*;
import  java.util.*;

public class CoffeeShopApplication{

	private static BufferedReader  stdIn =
		new  BufferedReader(new  InputStreamReader(System.in));
	private static PrintWriter  stdOut =
		new  PrintWriter(System.out, true);
	private static PrintWriter  stdErr =
		new  PrintWriter(System.err, true);

	private CoffeeShop coffeeShop;

	private static final int MIN_NUMBER = 0;
	
	private static final int MAX_NUMBER = 50;

	private static final double MIN_COST = 2.0;
	
	private static final double MAX_COST = 50.0;

	public static void main(String[]  args) throws IOException  {

		CoffeeShopApplication application = new  CoffeeShopApplication();

		application.run();
	}

	private void run() throws IOException  {

		coffeeShop = new  CoffeeShop();

		int  choice = getChoice();

		while (choice != 0)  {

			if (choice == 1)  {

				coffeeShop.addCoffee(readCoffee());
			} else if (choice == 2)  {

				stdOut.println(coffeeShop.toString());
			} else if (choice == 3)  {

				stdOut.println("Total Cost: " + coffeeShop.getTotalCost());
			}

			choice = getChoice();
		}
	}

	private int  getChoice() throws IOException  {
		int i = 0;
		String input;
		System.out.println("0:退出\n" + "1:添加咖啡\n" + "2:显示所有咖啡信息\n" + "3:显示所有咖啡总成本");
		while (true) {
			try {
				input = stdIn.readLine();
				i = Integer.parseInt(input);
				if (!(i>=0&&i<=3)) {
					throw new OutException("输入不在0到3");
				} else {
					return i;
				}
			} catch (NumberFormatException nfe) {
				nfe.printStackTrace();
				stdErr.println("数字格式错误");
				stdOut.println("请重新输入");
				continue;
			} catch (OutException oe) {
				oe.printStackTrace();
				stdOut.println("请重新输入");
				continue;
			}
		}
	}

	private Coffee readCoffee() throws IOException {
		String str;
		int id;
		String name;
        String taste;
		double cost;
		do
		{
			stdErr.println();
			stdErr.println("输入id,name,taste,cost并以下划线分割");   
            str = stdIn.readLine();
			String[] newCoffeeProduct = str.split("_");
			if(newCoffeeProduct.length != 4)
				stdErr.println("输入错误");
			else
			{
                String newid = newCoffeeProduct[0];
				try
				{
					int temp = Integer.parseInt(newid);
					if(temp < MIN_NUMBER || temp > MAX_NUMBER)
					{
						stdErr.println("输入错误");
						continue;
					}
					else
					    id = temp;
				}
				catch(NumberFormatException nfe)
				{
					stdErr.println(nfe);
					continue;
				}
				String newname = newCoffeeProduct[1];
				String newtaste = newCoffeeProduct[2];
				name = newname;
				taste = newtaste;
				try
				{
                    String newcost = newCoffeeProduct[3];
					double temp = Double.parseDouble(newcost);
					if(temp < MIN_COST || temp > MAX_COST)
					    stdErr.println("输入错误");
					else
					{
					    cost = temp;
						break;
					}
				}
				catch(NumberFormatException nfe)
				{
					stdErr.println(nfe);
				}
			}
		}while(true);
		Coffee res = new Coffee(id, name, taste, cost);
		return res;
	}

	class OutException extends Exception {
		public OutException(String message) {
			super(message);
		}
	}
}