package cn.edu.nwpu.soft;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.alibaba.fastjson2.annotation.JSONField;

/**
 * 
 * @author wben
 *
 */
public class StudentInfo {
	private String studentNumber;
	private String studentName;
	private char gander;
	@JSONField(format="yyyy年MM月dd日")
	private Date birthday;
	private String academy;
	private String major;
	
	public StudentInfo(String studentNumber, String studentName, char gander, Date birthday, String academy,
			String major) {
		super();
		this.studentNumber = studentNumber;
		this.studentName = studentName;
		this.gander = gander;
		this.birthday = birthday;
		this.academy = academy;
		this.major = major;
	}

	public String getStudentNumber() {
		return studentNumber;
	}

	public void setStudentNumber(String studentNumber) {
		this.studentNumber = studentNumber;
	}

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public char getGander() {
		return gander;
	}

	public void setGander(char gander) {
		this.gander = gander;
	}

	public Date getBirthday() {
		return birthday;
	}

	public void setBirthday(Date birthday) {
		this.birthday = birthday;
	}

	public String getAcademy() {
		return academy;
	}

	public void setAcademy(String academy) {
		this.academy = academy;
	}

	public String getMajor() {
		return major;
	}

	public void setMajor(String major) {
		this.major = major;
	}
	
	public String toString() {
		SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
		String dateString = format.format(birthday);
		return "studentNumber: "+studentNumber+"studentName: "+studentName+"gander: "+gander+"birthday: "+dateString+"academy: "+academy+"major: "+major;
	}
}
