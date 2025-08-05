package com.app.HealthNest_UI_1_2.model;


import lombok.Data;
import javax.persistence.Column;
import javax.persistence.DiscriminatorColumn;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.Table;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;


 
import com.app.HealthNest_UI_1_2.model.Notification;
import com.app.HealthNest_UI_1_2.model.PrescribedItem;
import com.app.HealthNest_UI_1_2.model.Qualification;
import com.app.HealthNest_UI_1_2.model.Slot;
import com.app.HealthNest_UI_1_2.model.Doctor;
import com.app.HealthNest_UI_1_2.model.Weekday;
import com.app.HealthNest_UI_1_2.model.Specialty;
import com.app.HealthNest_UI_1_2.model.Prescription;
import com.app.HealthNest_UI_1_2.model.Reminder;
import com.app.HealthNest_UI_1_2.model.SpecialtyCategory;
import com.app.HealthNest_UI_1_2.model.Document;
import com.app.HealthNest_UI_1_2.model.Availability;
import com.app.HealthNest_UI_1_2.model.LabTest;
import com.app.HealthNest_UI_1_2.model.Chatroom;
import com.app.HealthNest_UI_1_2.model.Patient;
import com.app.HealthNest_UI_1_2.model.Review;
import com.app.HealthNest_UI_1_2.model.ChatMessage;
import com.app.HealthNest_UI_1_2.model.Clinic;
import com.app.HealthNest_UI_1_2.model.Appointment;
import com.app.HealthNest_UI_1_2.model.Payment;
import com.app.HealthNest_UI_1_2.model.complex.MedicalInformation;
import com.app.HealthNest_UI_1_2.model.complex.Address;
import com.app.HealthNest_UI_1_2.enums.Gender;
import com.app.HealthNest_UI_1_2.enums.AppointmentStatus;
import com.app.HealthNest_UI_1_2.enums.PaymentStatus;
import com.app.HealthNest_UI_1_2.enums.NotificationType;
import com.app.HealthNest_UI_1_2.enums.PrescribedItemType;
import com.app.HealthNest_UI_1_2.enums.BookingStatus;
import com.app.HealthNest_UI_1_2.enums.BeforeOrAfter;
import com.app.HealthNest_UI_1_2.enums.ReminderType;
import com.app.HealthNest_UI_1_2.enums.Day;
import com.app.HealthNest_UI_1_2.enums.BookingType;
import com.app.HealthNest_UI_1_2.enums.PaymentMethod;
import com.app.HealthNest_UI_1_2.converter.BookingStatusConverter;
import com.app.HealthNest_UI_1_2.converter.PrescribedItemTypeConverter;
import com.app.HealthNest_UI_1_2.converter.PaymentMethodConverter;
import com.app.HealthNest_UI_1_2.converter.AppointmentStatusConverter;
import com.app.HealthNest_UI_1_2.converter.DayConverter;
import com.app.HealthNest_UI_1_2.converter.BookingTypeConverter;
import com.app.HealthNest_UI_1_2.converter.BeforeOrAfterConverter;
import com.app.HealthNest_UI_1_2.converter.ReminderTypeConverter;
import com.app.HealthNest_UI_1_2.converter.PaymentStatusConverter;
import com.app.HealthNest_UI_1_2.converter.GenderConverter;
import com.app.HealthNest_UI_1_2.converter.NotificationTypeConverter;
import com.app.HealthNest_UI_1_2.converter.DurationConverter;
import com.app.HealthNest_UI_1_2.converter.UUIDToByteConverter;
import com.app.HealthNest_UI_1_2.converter.UUIDToStringConverter;

import com.sap.olingo.jpa.metadata.core.edm.annotation.EdmFunction;
import lombok.Data;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.time.Duration;
import java.util.Date;
import java.sql.Timestamp;
import java.sql.Time;
import java.util.List;
import java.util.Objects;

import javax.persistence.AttributeOverride;
import javax.persistence.AttributeOverrides;
import javax.persistence.CascadeType;
import javax.persistence.CollectionTable;
import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.DiscriminatorValue;
import javax.persistence.ElementCollection;
import javax.persistence.Embedded;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Lob;
import com.sap.olingo.jpa.metadata.core.edm.annotation.EdmMediaStream;

@Entity(name = "Doctor")
@Table(name = "\"Doctor\"", schema =  "\"healthnest_ui_1_2_151\"")
@Data
                        
public class Doctor {
	public Doctor () {   
  }
	  
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "\"DoctorId\"", nullable = true )
  private Long doctorId;
	  
  @Column(name = "\"Name\"", nullable = true )
  private String name;
  
	  
  @Column(name = "\"Experience\"", nullable = true )
  private String experience;
  
	  
  @Column(name = "\"About\"", nullable = true )
  private String about;
  
	  
  @Column(name = "\"RegistrationNumber\"", nullable = true )
  private Long registrationNumber;
  
	  
  @Column(name = "\"IsApprovedByClinic\"", nullable = true )
  private Boolean isApprovedByClinic;
  
	  
  @Column(name = "\"ConsultationFee\"", nullable = true )
  private Double consultationFee;
  
	  
  @Column(name = "\"ReviewCount\"", nullable = true )
  private Integer reviewCount;
  
	  
  @Column(name = "\"OverallRating\"", nullable = true )
  private Integer overallRating;
  
	  
  @Column(name = "\"IsWeekly\"", nullable = true )
  private Boolean isWeekly;
  
	  
  @Column(name = "\"DateOfJoining\"", nullable = true )
  @Temporal(value = TemporalType.DATE)
  private Date dateOfJoining;  
  
  
  
  
	
	@OneToOne(cascade = CascadeType.PERSIST)
	@JoinColumn(name = "\"DoctorDoctorImage\"", referencedColumnName = "\"DocId\"", insertable = false, updatable = false)
	private Document doctorImage;
	
	@Column(name = "\"DoctorDoctorImage\"")
	private Long doctorDoctorImage;

	@OneToOne(cascade = CascadeType.PERSIST)
	@JoinColumn(name = "\"DoctorSpeciality\"", referencedColumnName = "\"DocSpeId\"", insertable = false, updatable = false)
	private Specialty speciality;
	
	@Column(name = "\"DoctorSpeciality\"")
	private Long doctorSpeciality;
   
	
@OneToMany(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE})
@JoinTable(
            name="\"DoctorQualifications\"",
            joinColumns = @JoinColumn( name="\"DoctorId\""),
            inverseJoinColumns = @JoinColumn( name="\"QualificationId\""), schema = "\"healthnest_ui_1_2_151\"")
private List<Qualification> qualifications = new ArrayList<>();


@OneToMany(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE})
@JoinTable(
            name="\"DoctorPatientAppointments\"",
            joinColumns = @JoinColumn( name="\"DoctorId\""),
            inverseJoinColumns = @JoinColumn( name="\"AppointmentId\""), schema = "\"healthnest_ui_1_2_151\"")
private List<Appointment> patientAppointments = new ArrayList<>();


@OneToMany(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE})
@JoinTable(
            name="\"DoctorAvailabilities\"",
            joinColumns = @JoinColumn( name="\"DoctorId\""),
            inverseJoinColumns = @JoinColumn( name="\"SlotId\""), schema = "\"healthnest_ui_1_2_151\"")
private List<Slot> availabilities = new ArrayList<>();


@OneToMany(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE})
@JoinTable(
            name="\"DoctorPayments\"",
            joinColumns = @JoinColumn( name="\"DoctorId\""),
            inverseJoinColumns = @JoinColumn( name="\"PaymentId\""), schema = "\"healthnest_ui_1_2_151\"")
private List<Payment> payments = new ArrayList<>();


@OneToMany(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE})
@JoinTable(
            name="\"DoctorDoctorChatrooms\"",
            joinColumns = @JoinColumn( name="\"DoctorId\""),
            inverseJoinColumns = @JoinColumn( name="\"ChatroomId\""), schema = "\"healthnest_ui_1_2_151\"")
private List<Chatroom> doctorChatrooms = new ArrayList<>();


@OneToMany(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE})
@JoinTable(
            name="\"DoctorCertifications\"",
            joinColumns = @JoinColumn( name="\"DoctorId\""),
            inverseJoinColumns = @JoinColumn( name="\"DocId\""), schema = "\"healthnest_ui_1_2_151\"")
private List<Document> certifications = new ArrayList<>();


@OneToMany(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE})
@JoinTable(
            name="\"DoctorWeeklyScheduleByDays\"",
            joinColumns = @JoinColumn( name="\"DoctorId\""),
            inverseJoinColumns = @JoinColumn( name="\"WeekdayId\""), schema = "\"healthnest_ui_1_2_151\"")
private List<Weekday> weeklyScheduleByDays = new ArrayList<>();
  
  
  
  
  
  
  
  
  
  @Override
  public String toString() {
	return "Doctor [" 
  + "DoctorId= " + doctorId  + ", " 
  + "Name= " + name  + ", " 
  + "Experience= " + experience  + ", " 
  + "About= " + about  + ", " 
  + "RegistrationNumber= " + registrationNumber  + ", " 
  + "IsApprovedByClinic= " + isApprovedByClinic  + ", " 
  + "ConsultationFee= " + consultationFee  + ", " 
  + "ReviewCount= " + reviewCount  + ", " 
  + "OverallRating= " + overallRating  + ", " 
  + "IsWeekly= " + isWeekly  + ", " 
  + "DateOfJoining= " + dateOfJoining 
 + "]";
	}
	
}