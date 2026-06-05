package dao;

import java.util.Scanner;

import javax.swing.plaf.basic.BasicGraphicsUtils;

import dto.StudentDto;

// Data Access Object
public class StudentDao {

	Scanner sc = new Scanner(System.in);
	
	private StudentDto students[] = {
			new StudentDto("홍길동", 24, 171.1, 90, 80, 85),
			new StudentDto("성춘향", 15, 154.3, 90, 60, 50),
			new StudentDto("일지매", 22, 180.2, 85, 75, 90)			
	};
	private int count;
	
	public StudentDao() {
		//students = new StudentDto[10];
		count = 3;
	}
	
	public void insert() {
		System.out.println("학생정보 추가 >>");
		
		System.out.print("이름 = ");
		String name = sc.next();
		
		System.out.print("나이 = ");
		int age = sc.nextInt();
		
		System.out.print("키 = ");
		double height = sc.nextDouble();
		
		System.out.print("국어 = ");
		int kor = sc.nextInt();
		
		System.out.print("영어 = ");
		int eng = sc.nextInt();
		
		System.out.print("수학 = ");
		int math = sc.nextInt();
		
		students[count] = new StudentDto(name, age, height, kor, eng, math);
//		count++;
	}
	public void delete() {	// 이름 -> "", 나이 -> 0
		System.out.println("학생정보 삭제입니다");
//		String delName = sc.next();
//		
//		int index = -1;
//		
//		for (int i = 0; i < students.length; i++) {
//			if(students[i] != null && students[i].getName().equals(delName) ) {
//				index = i;
//				break;
//			}
//		}
		
		int index = search();
		
		if(index == -1) {
			System.out.println("학생정보를 찾을 수 없습니다");
		}else {
			students[index].setName("");
			students[index].setAge(0);
			students[index].setHeight(0.0);
			students[index].setKor(0);
			students[index].setEng(0);
			students[index].setMath(0);
			
			System.out.println("학생정보를 삭제하였습니다");
		}
		
//		if(index != -1) {
//			System.out.println(delName + "을 삭제 하겠습니다");
//			students[index].setName("");
//			students[index].setAge(0);
//			students[index].setHeight(0);
//			students[index].setKor(0);
//			students[index].setEng(0);
//			students[index].setMath(0);
//		}
		
	}
	public void select() {	// 이름 -> 출력
		System.out.println("학생정보를 검색합니다");
		// 이름입력
		System.out.println("이름 = ");
		String searchName = sc.next();
		
		//배열 -> index
		int index = -1;
		for (int i = 0; i < students.length; i++) {
			if(students[i] != null && students[i].getName().equals(searchName) ) {
				index = i;
				break;
			}
		}
		if(index != -1) {			
			System.out.println(students[index].toString());			
		}
		else {
			System.out.println("학생정보를 찾을 수 없습니다");
		}
	}
	public void update() {	// 이름 -> 수정: 국어, 수학, 영어
		System.out.println("학생정보 수정입니다");
//		String upName = sc.next();
//		int newKor = 0;
//		int newEng = 0;
//		int newMath = 0;
//		int index = -1;
//		
//		for (int i = 0; i < students.length; i++) {
//			if(students[i] != null && students[i].getName().equals(upName) ) {
//				index = i;
//				break;
//			}
//		}
		
		int index = search();
		
		
		if(index == -1) {
			System.out.println("학생정보를 찾을 수 없습니다");
			return;
		}
		
		System.out.println("수정 할 데이터를 입력해 주세요");
		System.out.print("국어 = ");
		int kor = sc.nextInt();
		
		System.out.print("영어 = ");
		int eng = sc.nextInt();
		
		System.out.print("수학 = ");
		int math = sc.nextInt();
//			System.out.println("국어 : ");
//			newKor = sc.nextInt();
//			students[index].setKor(newKor);
//			
//			System.out.println("영어 : ");
//			newEng = sc.nextInt();
//			students[index].setEng(newEng);
//			
//			System.out.println("수학 : ");
//			newMath = sc.nextInt();
//			students[index].setMath(newMath);
//			
//			System.out.println(students[index].toString());
		
		students[index].setKor(kor);
		students[index].setEng(eng);
		students[index].setMath(math);
		
		System.out.println(students[index].toString());
	}
	
	public void top() {
		System.out.println("과목에 대한 top 점수와 학생명을 출력합니다");
		
		System.out.println("원하는 과목의 번호를 입력(국어(1), 영어(2), 수학(3)) = ");
		int number = sc.nextInt();
		
		
		int max = 0;
		if(number ==1 ) {	// 국어
			max = students[0].getKor();
			for (int i = 0; i < students.length; i++) {
				if(students[i].getKor() > max) {
					max = students[i].getKor();
				}
			}
		
			for (int i = 0; i < students.length; i++) {
				if(max == students[i].getKor()) {
					System.out.print("국어의 최고 점수는 " + max + "점이고" );
					System.out.println(" 학생의 이름은 " + students[i].getName() + "입니다");
				}
			}
		}
		else if(number == 2) {	// 영어
			
		}
		else if(number == 3) {	// 수학
			
		}
		
		
	}
	
	public int search() {
		System.out.println("이름 = ");
		String searchName = sc.next();
		
		//배열 -> index
		int index = -1;
		for (int i = 0; i < students.length; i++) {
			if(students[i] != null && students[i].getName().equals(searchName) ) {
				index = i;
				break;
			}
		}
		return index;
	}
	public void allprint() {
		for (StudentDto dto : students) {
			if(dto != null && !dto.getName().equals("")) {
				System.out.println(dto.toString());
			}
		}
	}
	public void cls() {
		
		int kor[] = new int[students.length];
		for (int i = 0; i < students.length; i++) {           
			if(students[i] != null);{
				kor[i] = students[i].getKor();
					
			}		
		}
		for (int i = 0; i < kor.length - 1; i++) {           
            for (int j = i + 1; j < kor.length; j++) {
            	if(kor[i] < kor[j]) {
                    int temp = kor[i];
                    kor[i] = kor[j];
                    kor[j] = temp;
            
            	}
            }	            	
		}
		int index = -1;
		for (int i = 0; i < students.length; i++) {
			if(students[i] != null && students[i].getKor() ==  kor[0] ) {
				index = i;
				break;
			}
		}
		System.out.println("국어 1등 = " + students[index].getName() + " " + students[index].getKor() + "점");
		
		int eng[] = new int[students.length];
		for (int i = 0; i < students.length; i++) {           
			if(students[i] != null);{
				eng[i] = students[i].getEng();
					
			}		
		}
		for (int i = 0; i < kor.length - 1; i++) {           
            for (int j = i + 1; j < eng.length; j++) {
            	if(eng[i] < eng[j]) {
                    int temp = eng[i];
                    eng[i] = eng[j];
                    eng[j] = temp;
            
            	}
            }	            	
		}
		index = -1;
		for (int i = 0; i < students.length; i++) {
			if(students[i] != null && students[i].getEng() ==  eng[0] ) {
				index = i;
				break;
			}
		}
		System.out.println("영어 1등 = " + students[index].getName() + " " + students[index].getEng() + "점");
		
		int math[] = new int[students.length];
		for (int i = 0; i < students.length; i++) {           
			if(students[i] != null);{
				math[i] = students[i].getMath();
					
			}		
		}
		for (int i = 0; i < math.length - 1; i++) {           
            for (int j = i + 1; j < math.length; j++) {
            	if(math[i] < math[j]) {
                    int temp = math[i];
                    math[i] = math[j];
                    math[j] = temp;
            
            	}
            }	            	
		}
		index = -1;
		for (int i = 0; i < students.length; i++) {
			if(students[i] != null && students[i].getMath() ==  math[0] ) {
				index = i;
				break;
			}
		}
		System.out.println("수학 1등 = " + students[index].getName() + " " + students[index].getMath() + "점");
	}
	
	public void sum() {
		System.out.println("학생점수의 총점과 평균입니다");
		for (int i = 0; i < students.length; i++) {
			String name = students[i].getName();
			int sum = students[i].getKor() + students[i].getEng() + students[i].getMath();
			
			double avg = Math.round(((double)sum / 3) * 10) / 10;
			System.out.println("이름 : " + name + " 총점 : " + sum + " 평균 : " + avg);
		}
	}
	public void sum_avg() {
		System.out.println("학생점수의 총점과 평균입니다");
		for (int i = 0; i < students.length; i++) {
			int sum = students[i].getKor() + students[i].getEng() + students[i].getMath();
			double avg = (double)sum / 3;
			System.out.println(students[i].getName() + "> 총점:" + sum + " 평균: " + avg);
			
		}
	}
}
