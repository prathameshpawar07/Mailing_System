package Mail;

import java.util.ArrayList;
import java.util.Scanner;
import java.time.*;

class Mail {
	private LocalDate date;
	private LocalTime time;
	private String from;
	private String to;
	private String subject;
	private String desc;

	Mail(LocalDate date, LocalTime time, String from, String to, String subject, String desc) {
		super();
		this.date = date;
		this.time = time;
		this.from = from;
		this.to = to;
		this.subject = subject;
		this.desc = desc;
	}

	public String getTo() {
		return this.to;
	}

	public String setTo(String newTo) {
		return this.to = newTo;
	}

	public String setSubject(String newSubject) {
		return this.subject = newSubject;
	}

	public String setDesc(String newDesc) {
		return this.desc = newDesc;
	}

	public void displayMail() {
		System.out.println("From: " + from);
		System.out.println("To: " + to);
		System.out.println("Subject: " + subject);
		System.out.println("Desc: " + desc);
		System.out.println("Date: " + date + " Time: " + time);
	}
}

class User {
	private String username;
	private String email;
	private String password;
	private String dob;
	private long contact;

	private ArrayList<Mail> inbox = new ArrayList<>();
	private ArrayList<Mail> sent = new ArrayList<>();
	private ArrayList<Mail> draft = new ArrayList<>();
	private ArrayList<Mail> starred = new ArrayList<>();
	private ArrayList<Mail> bin = new ArrayList<>();

	User(String username, String email, String password, String dob, long contact) {
		super();
		this.username = username;
		this.email = email;
		this.password = password;
		this.dob = dob;
		this.contact = contact;
	}

	public String getEmail() {
		return this.email;
	}

	public String getPassword() {
		return this.password;
	}

	public ArrayList<Mail> getInbox() {
		return this.inbox;
	}

	public ArrayList<Mail> getSendBox() {
		return this.sent;
	}

	public ArrayList<Mail> getDraft() {
		return this.draft;
	}
}

class Gmail {

	private ArrayList<User> listUser = new ArrayList<>();

	public void launchApp() {
		System.out.println("1.Existing User \n 2.Create New Account");
		System.out.println("enter your Option :");
		int opt = new Scanner(System.in).nextInt();

		switch (opt) {
		case 1 -> login();
		case 2 -> createAccount();
		default -> System.out.println("Invalid option");
		}
	}

	private void login() {
		if (listUser.isEmpty()) {
			System.out.println("no data avail");
			return;
		}
		System.out.println("login");
		System.out.println("Email:");
		String email = new Scanner(System.in).next();
		if (!(email.endsWith("@gmail.com")))
			email += "@gmail.com";

		System.out.println("Password");
		String password = new Scanner(System.in).next();
		boolean assump = false;

		for (User object : listUser) {
			if (email.equals(object.getEmail()) && password.equals(object.getPassword())) {
				assump = true;
				features(object);
			}
		}

		if (!assump)
			System.out.println("invalid cred");
	}

	private void createAccount() {
		System.out.println("Account create module");
		System.out.println("FirstName:");
		String firstName = new Scanner(System.in).next();

		System.out.println("lastname:");
		String lastName = new Scanner(System.in).next();

		String username = firstName + " " + lastName;

		String email = "";
		emailCheck: for (;;) {
			System.out.println("Email");
			email = new Scanner(System.in).next();

			boolean cond = checkEmail(email);
			if (cond) {
				System.out.println("Username already taken");
				System.out.println("Suggestion:");
				String[] arr = suggestion(firstName);

				int srno = 1;
				for (String sugg : arr) {
					System.out.println(srno++ + " :" + sugg);
				}

				System.out.println("Do u want to use suggested");
				String resp = new Scanner(System.in).next().toUpperCase();

				if (resp.equals("YES")) {
					System.out.println("Enter your option:");
					int suggOpt = new Scanner(System.in).nextInt();

					if (suggOpt >= 1 && suggOpt <= 3) {
						email = arr[suggOpt - 1] + "@gmail.com";
						break emailCheck;
					} else {
						System.out.println("invalid opt");
					}
				} else {
					continue emailCheck;
				}
			} else {
				break emailCheck;
			}
		}

		if (!email.endsWith("@gmail.com"))
			email += "@gmail.com";

		System.out.println("password");
		String password = new Scanner(System.in).next();

		System.out.println("date of birth:");
		String dob = new Scanner(System.in).next();

		System.out.println("contact:");
		long contact = new Scanner(System.in).nextLong();

		User user = new User(username, email, password, dob, contact);
		listUser.add(user);

		System.out.println("User account create successfully");
	}

	private String[] suggestion(String firstName) {
		String[] arr = new String[3];
		int indx = 0;

		for (int count = 1; count <= 3;) {
			String sugg = firstName + (int) (Math.random() * 1000);
			boolean cond = checkEmail(sugg);

			if (!cond) {
				arr[indx++] = sugg;
				count++;
			}
		}
		return arr;
	}

	private boolean checkEmail(String email) {
		for (User obj : listUser) {
			if (email.equals(obj.getEmail())) {
				return true;
			}
		}
		return false;
	}

	private void features(User curr) {
		for (;;) {
			System.out.println("****Features****");
			System.out.println("1.Compose");
			System.out.println("2. Send mail");
			System.out.println("3. Inbox");
			System.out.println("4. Draft");
			System.out.println("7. Logout");

			int option = new Scanner(System.in).nextInt();

			switch (option) {
			case 1 -> composeMail(curr);
			case 2 -> sendMail(curr);
			case 3 -> inboxMail(curr);
			case 4 -> draft(curr);
			case 7 -> logout(curr);
			}
		}
	}

	private void logout(User curr) {
		System.out.println(curr.getEmail() + " thank you");
		System.out.println("Logout successfully");
		launchApp();
	}

	private void sendMail(User curr) {
		if (curr.getSendBox().isEmpty()) {
			System.out.println("no mail");
			return;
		}
		for (Mail obj : curr.getSendBox()) {
			obj.displayMail();
		}
	}

	private void inboxMail(User curr) {
		if (curr.getInbox().isEmpty()) {
			System.out.println("No mail");
			return;
		}
		for (Mail obj : curr.getInbox()) {
			obj.displayMail();
		}
	}

	private void draft(User curr) {
		if (curr.getDraft().isEmpty()) {
			System.out.println("No mail");
			return;
		}

		int cnt = 1;
		for (Mail obj : curr.getDraft()) {
			System.out.println("Sr no:" + cnt++);
			obj.displayMail();
		}
	}

	private void composeMail(User curr) {
		System.out.println("Compose");

		String from = curr.getEmail();
		System.out.println("from:" + from);

		String to = "";
		for (;;) {
			System.out.println("To :");
			to = new Scanner(System.in).next();

			if (checkEmail(to)) {
				break;
			} else {
				System.out.println("invalid email");
			}
		}

		System.out.println("subject :");
		String subject = new Scanner(System.in).nextLine();

		System.out.println("desc :");
		String desc = new Scanner(System.in).nextLine();

		Mail mail = new Mail(LocalDate.now(), LocalTime.now(), from, to, subject, desc);

		System.out.println("DO u want to send:");
		String resp = new Scanner(System.in).next().toUpperCase();

		if (resp.equals("YES")) {
			User receiver = fetchReceiverObject(to);
			if (receiver != null) {
				receiver.getInbox().add(mail);
				curr.getSendBox().add(mail);
			}
		} else {
			curr.getDraft().add(mail);
		}
	}

	private User fetchReceiverObject(String email) {
		for (User obj : listUser) {
			if (obj.getEmail().equals(email))
				return obj;
		}
		return null;
	}
}

public class DriverExampleMail {
	public static void main(String[] args) {
		new Gmail().launchApp();
	}
}