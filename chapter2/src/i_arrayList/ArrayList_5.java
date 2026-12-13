package i_arrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class ArrayList_5 {

	public static void main(String[] args) {
		ArrayList<String> todoList = new ArrayList<>();
		Scanner sc = new Scanner(System.in);

		System.out.println("할 일을 추가하려면 '입력', 삭제하려면 '삭제', 종료하려면 '종료'");

		while (true) {
			System.out.print("명령어 입력: ");
			String command = sc.nextLine().trim();

			if (command.equals("입력")) {
				System.out.print("추가할 할 일: ");
				String task = sc.nextLine();
				todoList.add(task);
				printTodoList(todoList);

			} else if (command.equals("삭제")) {
				if (todoList.isEmpty()) {
					System.out.println("삭제할 할 일이 없습니다.");
					continue;
				}
				System.out.print("삭제할 번호: ");
				int delNum = Integer.parseInt(sc.nextLine().trim());

				// 1번부터 시작하는 번호를 0번부터 시작하는 인덱스로 변환해 삭제
				if (delNum >= 1 && delNum <= todoList.size()) {
					todoList.remove(delNum - 1);
					System.out.println("삭제되었습니다.");
					printTodoList(todoList);
				} else {
					System.out.println("잘못된 번호입니다. (1~" + todoList.size() + ")");
				}

			} else if (command.equals("종료")) {
				System.out.println("프로그램을 종료합니다.");
				break;

			} else {
				System.out.println("'입력', '삭제', '종료' 중에서 입력해주세요.");
			}
		}

		sc.close();
	}

	private static void printTodoList(ArrayList<String> todoList) {
		System.out.println("\n ToDo List");
		for (int i = 0; i < todoList.size(); i++) {
			System.out.println((i + 1) + ". " + todoList.get(i));
		}
		System.out.println();
	}
}