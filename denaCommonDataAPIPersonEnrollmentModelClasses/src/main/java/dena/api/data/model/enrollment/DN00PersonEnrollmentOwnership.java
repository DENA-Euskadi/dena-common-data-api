package dena.api.data.model.enrollment;



import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallField.MarshallFieldAsXml;
import r01f.objectstreamer.annotations.MarshallType;
import r01f.types.contact.PersonFullName;
import r01f.util.types.Strings;

@MarshallType(as = "personEnrollmentOwnership")
@Accessors(prefix = "_")
public class DN00PersonEnrollmentOwnership 
	implements DN00IsPersonEnrollmentDataObject {

	private static final long serialVersionUID = -1527711611690417011L;
///////////////////////////////////////////////////////////////////////////////
// TYPE
//////////////////////////////////////////////////////////////////////////////
    public static enum Type {
        SELF,          // The student enrolls themselves
        LEGAL_GUARDIAN // An adult enrolls a minor (child/ward)
    }
///////////////////////////////////////////////////////////////////////////////
// FIELDS
//////////////////////////////////////////////////////////////////////////////
      @MarshallField(as="type",
                    whenXml=@MarshallFieldAsXml(attr=true))
      @Setter @Getter  private  Type _type;
     
      @MarshallField(as="legalGuardian")
      @Setter @Getter private  PersonFullName _guardian; // if provided
      
      @MarshallField(as="student")
      @Setter @Getter private  PersonFullName _student;  // if provide when type is LEGAL_GUARDIAN      
//////////////////////////////////////////////////////////////////////////////
// CONSTRUCTOR
//////////////////////////////////////////////////////////////////////////////
      public DN00PersonEnrollmentOwnership(final DN00PersonEnrollmentOwnership.Type type){
    	  _type = type;
      } 
///////////////////////////////////////////////////////////////////////////////
//
//////////////////////////////////////////////////////////////////////////////  
    public static DN00PersonEnrollmentOwnership self() {
        return new DN00PersonEnrollmentOwnership(Type.SELF);
    }  
    public static DN00PersonEnrollmentOwnership byGuardian(final String studentName, final String studentSurnName1,final String studentSurnName2 ) {   
    	DN00PersonEnrollmentOwnership os =   new DN00PersonEnrollmentOwnership(Type.LEGAL_GUARDIAN );
    	os.setStudent(PersonFullName.of(studentName, studentSurnName1, studentSurnName2)); 
    	return os;
    }  
    public boolean isSelf() {
        return _type == Type.SELF;
    }
  
    @Override
    public String toString() {
        if (isSelf()) {
            return "Ownership: SELF";
        }
        return Strings.customized("Ownership: LEGAL_GUARDIAN [{}]", _student.asFullTextSummarizable());
    }
}