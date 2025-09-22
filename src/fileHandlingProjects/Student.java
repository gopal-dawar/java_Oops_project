package fileHandlingProjects;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Student {
	private int id;
	private String fName;
	private String mName;
	private String lName;
	private long phoneNumber;
	private int rollNumber;
	static Scanner sc = new Scanner(System.in);

	@Override
	public String toString() {
		return "\nStudent id : " + id + "\nRoll Number : " + rollNumber + "\nFirst Name : " + fName + "\nMiddle Name : "
				+ mName + "\nLast Name : " + lName + "\nPhone Number : " + phoneNumber;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getfName() {
		return fName;
	}

	public void setfName(String fName) {
		this.fName = fName;
	}

	public String getmName() {
		return mName;
	}

	public void setmName(String mName) {
		this.mName = mName;
	}

	public String getlName() {
		return lName;
	}

	public void setlName(String lName) {
		this.lName = lName;
	}

	public long getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(long phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public int getRollNumber() {
		return rollNumber;
	}

	public void setRollNumber(int rollNumber) {
		this.rollNumber = rollNumber;
	}

	public void functionalityHandl() {
		String filePath = "D:\\java\\Files\\StudentData.txt";
		try {
			BufferedReader reader = new BufferedReader(new FileReader(filePath));
			String line = null;
			System.out.println("1. Print all data");
			System.out.println("2. Print separete data ");
			int select = sc.nextInt();
			sc.nextLine();
			String name = "";
			if (select == 2) {
				System.err.println("Enter name of student to print data : ");
				name = sc.nextLine();
			}
			boolean b = false;

			try {
				while ((line = reader.readLine()) != null) {
					updateDate(line);
					if (select == 1) {
						System.out.println(toString());
					} else if (select == 2) {

						if (name.equalsIgnoreCase(getfName())) {
							System.out.println(toString());
						} else {
							b = true;
						}
					}

				}
				if (b) {
					System.out.println("Not Found Data ");
					System.out.println("Please enter valid information ");
				}
				reader.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public void addData() {

		System.out.println("Enter id : ");
		int id = sc.nextInt();

		System.out.println("Enter roll Number : ");
		int rollNumber = sc.nextInt();
		sc.nextLine();

		System.out.println("Enter first name : ");
		String fName = sc.nextLine();

		System.out.println("Enter Middle name : ");
		String mName = sc.nextLine();

		System.out.println("Enter last name : ");
		String lName = sc.nextLine();

		System.out.println("Enter phone number : ");
		long phoneNumber = sc.nextLong();
		sc.nextLine();

		try {
			FileWriter writer = new FileWriter("D:\\java\\Files\\StudentData.txt", true);
			writer.write(id + " : ");
			writer.write(fName + " : ");
			writer.write(mName + " : ");
			writer.write(lName + " : ");
			writer.write(phoneNumber + " : ");
			writer.write(rollNumber + System.lineSeparator());
			writer.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public void updateDate(String line) {
		String[] data = line.trim().split(" : ");

		int id = Integer.parseInt(data[0]);
		setId(id);

		setfName(data[1]);
		setmName(data[2]);
		setlName(data[3]);

		long phoneNumber = Long.parseLong(data[4]);
		setPhoneNumber(phoneNumber);

		int rollNumber = Integer.parseInt(data[5]);
		setRollNumber(rollNumber);
	}

}
