import java.util.*;
import java.util.Scanner;
abstract class stock
{
 String itemn[]=new String[100];
 int itemid[]=new int[100];
 int itemq[]=new int[100];
 abstract void additem();
 byte l=0;
 int id,q;
}
class manage extends stock
{
 Scanner s=new Scanner(System.in); 
 void additem()
 {
  String c;
  while(true)
  {
   System.out.print("Enter item name  ");
   itemn[l]=s.next();
   System.out.print("Enter item id  ");
   itemid[l]=s.nextInt();
   int g=l;
   for(int i=g-1;i>=0;i--)
   {
    if(itemid[i]==itemid[l])
    {
      System.out.print("Enter new Item id  ");
      itemid[l]=s.nextInt();
    }
   }
   System.out.print("Enter item quantity  ");
   itemq[l]=s.nextInt();
   l++;
   System.out.print("Do you want to enter more items(y/n)  ");
   c=s.next();
   if(c.equals("n"))
   break;
  }
 }
  void updateq()
  {
   if(l==0)
   {
    System.out.print("You have not added any item ");
    return;
   }
   System.out.print("These items are available ");
   byte i;
   System.out.print("Enter the itemid you want to update ");
   id=s.nextInt();
   for( i=0;i<l;i++)
   {
    if(itemid[i]==id)
    {
     System.out.print("Enter the quantity to add ");
     q=s.nextInt();
     itemq[i]+=q;
     System.out.print("Quantity updated ");
     break;
     }
    }
   if(i==l)
   System.out.println("Item not found");
 }
}
interface inventory
{
 void viewitems();
}
interface remove
{
 void removes();
}
class view extends manage implements inventory,remove
{
 public void viewitems()
 {
  if(l==0)
  {
   System.out.println("You have not added any item");
   return;
  } 
  System.out.println("Itemid\tItemname\tItemquantity");
    System.out.println("-------  -----------   ------------");
  for(byte i=0;i<l;i++)
  {
  
   System.out.println("  "+itemid[i]+"        "+itemn[i]+"          "+itemq[i]);
  }                                                             
 }
 public void removes()
 {
  if(l==0)
  {
   System.out.println("You have not added any item");
   return;
  }
  viewitems();
  System.out.println("These items are available");
  byte i;
  System.out.print("Enter the item id you sold ");
  id=s.nextInt();
  for( i=0;i<l;i++)
  {
   if(itemid[i]==id)
   {
    System.out.print("Enter the quantity you sold ");
    while(true)
    {
     q=s.nextInt();
     if(q<=itemq[i])
     {
      itemq[i]-=q;
      System.out.print("Stock removed");
      break;
     }
     else
     {
      System.out.print("Enter correct quantity ");
     }
    }
    break;
   }
  }
  if(i==l)
   System.out.println("Item not found");
 }
 void lows()
 {
  if(l==0)
  {
   System.out.println("You have not added any item");
   return;
  }
  byte i;
  System.out.println("Itemid\tItemname\tItemquantity");
  System.out.println("-------  -----------   ------------");
  byte k=0;
  for(i=0;i<l;i++)
  {
   if(itemq[i]<10)
   {
    k=1;
    System.out.println("  "+itemid[i]+"          "+itemn[i]+"          "+itemq[i]);
   }
  }
  if(k==0)
  System.out.println("All items have a proper stock, There are no low stock items");
 }
}

class project5
{
 public static void main(String args[])
 {
  view v=new view();
  int ch;
  Scanner s=new Scanner(System.in);
  while(true)
  {
   System.out.println("\t\t\t STOCK MANAGEMENT \n");
   System.out.println("\t\t\t***************** \n\n");

   System.out.println("\t\t\t 1. Add item\n\t\t\t 2. Update quantity\n\t\t\t 3. Sell itemn\n\t\t\t 4. View Items\n\t\t\t 5. View low stock items\n\t\t\t 6. Exit\n\n\t\t\tEnter your choice [1-6] ? ");
   ch=s.nextInt();

   System.out.println("--------------------------------------------------------------------------------");
   byte i=0;
   switch(ch)
   {
    case 1:
    v.additem();
    break;
    case 2:
    v.viewitems();
    v.updateq();
    break;
    case 3:
    v.removes();
    break;
    case 4:
    v.viewitems();
    break;
    case 5:
    v.lows();
    break;
    case 6:
    System.out.println("Thank you for using our system!\nClosing stock management system............");
    System.exit(0);
    break;
    default:
    System.out.println("Enter correct choice");
   }
   System.out.println("\n-------------------------------------------------------------------------------");
  }
 }
}


