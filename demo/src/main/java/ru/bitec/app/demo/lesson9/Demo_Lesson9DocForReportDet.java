package ru.bitec.app.demo.lesson9;

import ru.bitec.gtk.core.jpa.EntityAbst;
import ru.bitec.gtk.core.jpa.LambdaGetter;
import ru.bitec.gtk.core.jpa.LambdaSetter;
import ru.bitec.common.exception.ApplicationRuntimeException;
import java.util.*;
import java.io.Serializable;
import org.eclipse.persistence.internal.descriptors.PersistenceObject;
import org.eclipse.persistence.descriptors.changetracking.ChangeTracker;
import org.eclipse.persistence.dynamic.DynamicEntity;
import org.eclipse.persistence.internal.descriptors.PersistenceEntity;
import org.eclipse.persistence.internal.weaving.PersistenceWeaved;
import org.eclipse.persistence.internal.weaving.PersistenceWeavedChangeTracking;
import org.eclipse.persistence.internal.weaving.PersistenceWeavedFetchGroups;
import org.eclipse.persistence.internal.weaving.PersistenceWeavedRest;
import org.eclipse.persistence.queries.FetchGroupTracker;


public class Demo_Lesson9DocForReportDet extends EntityAbst implements Serializable, Cloneable, PersistenceWeaved, PersistenceEntity, PersistenceObject, FetchGroupTracker, PersistenceWeavedFetchGroups, ChangeTracker, PersistenceWeavedChangeTracking, PersistenceWeavedRest, DynamicEntity {
  private Long id;
  private Long idClass;
  private String gid;
  private Long idDoc;
  private String sNumber;
  private String sBook;
  private java.math.BigDecimal nQty;
  private java.math.BigDecimal nPrice;
  private java.math.BigDecimal nSum;
  private String sNumber_dz;
  private java.math.BigDecimal sNumberBMs_dz;
  private Long sNumberidVer_dz;
  private Long nVersion_dz;
  private String gidRoot_dz;
  private String sHeadLine_dz;
  private String sMnemoCode_dz;
  private String sCreateUser_dz;
  private String sModifyUser_dz;
  private java.util.Date dModifyDate_dz;
  private java.util.Date dCreateDate_dz;
  private String jObjAttrs_dz;
  private String jSign_dz;
  private String jSig_dz;
  private String sBoPath_dz;
  private String jSysData_dz;
  private String sIdExt_dz;
  private String jIdExt_dz;
  
  
  private static Object getValue(Demo_Lesson9DocForReportDet obj, String attribute) {
    switch (attribute) {
      case "id": return obj.id;
      case "idClass": return obj.idClass;
      case "gid": return obj.gid;
      case "idDoc": return obj.idDoc;
      case "sNumber": return obj.sNumber;
      case "sBook": return obj.sBook;
      case "nQty": return obj.nQty;
      case "nPrice": return obj.nPrice;
      case "nSum": return obj.nSum;
      case "sNumber_dz": return obj.sNumber_dz;
      case "sNumberBMs_dz": return obj.sNumberBMs_dz;
      case "sNumberidVer_dz": return obj.sNumberidVer_dz;
      case "nVersion_dz": return obj.nVersion_dz;
      case "gidRoot_dz": return obj.gidRoot_dz;
      case "sHeadLine_dz": return obj.sHeadLine_dz;
      case "sMnemoCode_dz": return obj.sMnemoCode_dz;
      case "sCreateUser_dz": return obj.sCreateUser_dz;
      case "sModifyUser_dz": return obj.sModifyUser_dz;
      case "dModifyDate_dz": return obj.dModifyDate_dz;
      case "dCreateDate_dz": return obj.dCreateDate_dz;
      case "jObjAttrs_dz": return obj.jObjAttrs_dz;
      case "jSign_dz": return obj.jSign_dz;
      case "jSig_dz": return obj.jSig_dz;
      case "jSysData_dz": return obj.jSysData_dz;
      case "sIdExt_dz": return obj.sIdExt_dz;
      case "jIdExt_dz": return obj.jIdExt_dz;
      case "sBoPath_dz": return obj.sBoPath_dz;
      default: throw new ApplicationRuntimeException(String.format("Getter for attribute %s not found.", attribute));
    }
  }
  
  @SuppressWarnings("unchecked")
  private static void setValue(Demo_Lesson9DocForReportDet obj, String attribute, Object value) {
    switch (attribute) {
      case "id": obj.id = (Long) value; break;
      case "idClass": obj.idClass = (Long) value; break;
      case "gid": obj.gid = (String) value; break;
      case "idDoc": obj.idDoc = (Long) value; break;
      case "sNumber": obj.sNumber = (String) value; break;
      case "sBook": obj.sBook = (String) value; break;
      case "nQty": obj.nQty = (java.math.BigDecimal) value; break;
      case "nPrice": obj.nPrice = (java.math.BigDecimal) value; break;
      case "nSum": obj.nSum = (java.math.BigDecimal) value; break;
      case "sNumber_dz": obj.sNumber_dz = (String) value; break;
      case "sNumberBMs_dz": obj.sNumberBMs_dz = (java.math.BigDecimal) value; break;
      case "sNumberidVer_dz": obj.sNumberidVer_dz = (Long) value; break;
      case "nVersion_dz": obj.nVersion_dz = (Long) value; break;
      case "gidRoot_dz": obj.gidRoot_dz = (String) value; break;
      case "sHeadLine_dz": obj.sHeadLine_dz = (String) value; break;
      case "sMnemoCode_dz": obj.sMnemoCode_dz = (String) value; break;
      case "sCreateUser_dz": obj.sCreateUser_dz = (String) value; break;
      case "sModifyUser_dz": obj.sModifyUser_dz = (String) value; break;
      case "dModifyDate_dz": obj.dModifyDate_dz = (java.util.Date) value; break;
      case "dCreateDate_dz": obj.dCreateDate_dz = (java.util.Date) value; break;
      case "jObjAttrs_dz": obj.jObjAttrs_dz = (String) value; break;
      case "jSign_dz": obj.jSign_dz = (String) value; break;
      case "jSig_dz": obj.jSig_dz = (String) value; break;
      case "jSysData_dz": obj.jSysData_dz = (String) value; break;
      case "sIdExt_dz": obj.sIdExt_dz = (String) value; break;
      case "jIdExt_dz": obj.jIdExt_dz = (String) value; break;
      case "sBoPath_dz": obj.sBoPath_dz = (String) value; break;
      default: throw new ApplicationRuntimeException(String.format("Setter for attribute %s not found.", attribute));
    }
  }
  
  public Demo_Lesson9DocForReportDet(){}
  public Demo_Lesson9DocForReportDet(PersistenceObject object){}
  
  @Override
  public boolean hasField(String name) {
    try {
         getValue(this, name);
         return true;
    } catch (ApplicationRuntimeException e) {
         return false;
    }
  }
  
  //interface PersistenceObject
  
  @Override
  public Object _persistence_shallow_clone() {
      try {
          return this.clone();
      } catch (CloneNotSupportedException e) {
          throw new ApplicationRuntimeException(e);
      }
  }
  
  @Override
  public Object _persistence_new(PersistenceObject object) {
      return new Demo_Lesson9DocForReportDet(object);
  }
  
  @Override
  public Object _persistence_get(String attribute) {
      return getValue(this, attribute);
  }
  
  @Override
  public void _persistence_set(String attribute, Object value) {
      setValue(this, attribute, value);
  }
}
