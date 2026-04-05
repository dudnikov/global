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


public class Demo_Lesson9DocForReport extends EntityAbst implements Serializable, Cloneable, PersistenceWeaved, PersistenceEntity, PersistenceObject, FetchGroupTracker, PersistenceWeavedFetchGroups, ChangeTracker, PersistenceWeavedChangeTracking, PersistenceWeavedRest, DynamicEntity {
  private Long id;
  private Long idClass;
  private String gid;
  private String sNumDoc;
  private java.util.Date dDoc;
  private Long idState;
  private java.math.BigDecimal idStateMC;
  private Long idObjectType;
  private Long idLibrarian;
  private java.math.BigDecimal nSum;
  private Long idDepOwner;
  private String gidSrc;
  private String sNumDoc_dz;
  private java.math.BigDecimal sNumDocBMs_dz;
  private Long sNumDocidVer_dz;
  private Long nVersion_dz;
  private Long idLockUnit_dz;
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
  private List<Object> demo_Lesson9DocForReportDet;
  private List<Object> btk_AttachItem;
  private List<Object> btk_Object;
  
  
  private static Object getValue(Demo_Lesson9DocForReport obj, String attribute) {
    switch (attribute) {
      case "id": return obj.id;
      case "idClass": return obj.idClass;
      case "gid": return obj.gid;
      case "sNumDoc": return obj.sNumDoc;
      case "dDoc": return obj.dDoc;
      case "idState": return obj.idState;
      case "idStateMC": return obj.idStateMC;
      case "idObjectType": return obj.idObjectType;
      case "idLibrarian": return obj.idLibrarian;
      case "nSum": return obj.nSum;
      case "idDepOwner": return obj.idDepOwner;
      case "gidSrc": return obj.gidSrc;
      case "sNumDoc_dz": return obj.sNumDoc_dz;
      case "sNumDocBMs_dz": return obj.sNumDocBMs_dz;
      case "sNumDocidVer_dz": return obj.sNumDocidVer_dz;
      case "nVersion_dz": return obj.nVersion_dz;
      case "idLockUnit_dz": return obj.idLockUnit_dz;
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
      case "demo_Lesson9DocForReportDet": return obj.demo_Lesson9DocForReportDet;
      case "btk_AttachItem": return obj.btk_AttachItem;
      case "btk_Object": return obj.btk_Object;
      default: throw new ApplicationRuntimeException(String.format("Getter for attribute %s not found.", attribute));
    }
  }
  
  @SuppressWarnings("unchecked")
  private static void setValue(Demo_Lesson9DocForReport obj, String attribute, Object value) {
    switch (attribute) {
      case "id": obj.id = (Long) value; break;
      case "idClass": obj.idClass = (Long) value; break;
      case "gid": obj.gid = (String) value; break;
      case "sNumDoc": obj.sNumDoc = (String) value; break;
      case "dDoc": obj.dDoc = (java.util.Date) value; break;
      case "idState": obj.idState = (Long) value; break;
      case "idStateMC": obj.idStateMC = (java.math.BigDecimal) value; break;
      case "idObjectType": obj.idObjectType = (Long) value; break;
      case "idLibrarian": obj.idLibrarian = (Long) value; break;
      case "nSum": obj.nSum = (java.math.BigDecimal) value; break;
      case "idDepOwner": obj.idDepOwner = (Long) value; break;
      case "gidSrc": obj.gidSrc = (String) value; break;
      case "sNumDoc_dz": obj.sNumDoc_dz = (String) value; break;
      case "sNumDocBMs_dz": obj.sNumDocBMs_dz = (java.math.BigDecimal) value; break;
      case "sNumDocidVer_dz": obj.sNumDocidVer_dz = (Long) value; break;
      case "nVersion_dz": obj.nVersion_dz = (Long) value; break;
      case "idLockUnit_dz": obj.idLockUnit_dz = (Long) value; break;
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
      case "demo_Lesson9DocForReportDet": obj.demo_Lesson9DocForReportDet = (List<Object>) value; break;
      case "btk_AttachItem": obj.btk_AttachItem = (List<Object>) value; break;
      case "btk_Object": obj.btk_Object = (List<Object>) value; break;
      default: throw new ApplicationRuntimeException(String.format("Setter for attribute %s not found.", attribute));
    }
  }
  
  public Demo_Lesson9DocForReport(){}
  public Demo_Lesson9DocForReport(PersistenceObject object){}
  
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
      return new Demo_Lesson9DocForReport(object);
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
