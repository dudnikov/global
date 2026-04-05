package ru.bitec.app.demo.lesson3.live;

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


public class Demo_Lesson3Reference_live extends EntityAbst implements Serializable, Cloneable, PersistenceWeaved, PersistenceEntity, PersistenceObject, FetchGroupTracker, PersistenceWeavedFetchGroups, ChangeTracker, PersistenceWeavedChangeTracking, PersistenceWeavedRest, DynamicEntity {
  private Long id;
  private Long idClass;
  private String gid;
  private String sCode;
  private String sCaption;
  private String sDescription;
  private java.math.BigDecimal nAttr;
  private java.math.BigDecimal bAttr;
  private java.util.Date dAttr;
  private Long idRefAttr;
  private java.math.BigDecimal bNotActive;
  private java.util.Date dExpiryDate;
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
  private List<Object> btk_Object;
  
  
  private static Object getValue(Demo_Lesson3Reference_live obj, String attribute) {
    switch (attribute) {
      case "id": return obj.id;
      case "idClass": return obj.idClass;
      case "gid": return obj.gid;
      case "sCode": return obj.sCode;
      case "sCaption": return obj.sCaption;
      case "sDescription": return obj.sDescription;
      case "nAttr": return obj.nAttr;
      case "bAttr": return obj.bAttr;
      case "dAttr": return obj.dAttr;
      case "idRefAttr": return obj.idRefAttr;
      case "bNotActive": return obj.bNotActive;
      case "dExpiryDate": return obj.dExpiryDate;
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
      case "btk_Object": return obj.btk_Object;
      default: throw new ApplicationRuntimeException(String.format("Getter for attribute %s not found.", attribute));
    }
  }
  
  @SuppressWarnings("unchecked")
  private static void setValue(Demo_Lesson3Reference_live obj, String attribute, Object value) {
    switch (attribute) {
      case "id": obj.id = (Long) value; break;
      case "idClass": obj.idClass = (Long) value; break;
      case "gid": obj.gid = (String) value; break;
      case "sCode": obj.sCode = (String) value; break;
      case "sCaption": obj.sCaption = (String) value; break;
      case "sDescription": obj.sDescription = (String) value; break;
      case "nAttr": obj.nAttr = (java.math.BigDecimal) value; break;
      case "bAttr": obj.bAttr = (java.math.BigDecimal) value; break;
      case "dAttr": obj.dAttr = (java.util.Date) value; break;
      case "idRefAttr": obj.idRefAttr = (Long) value; break;
      case "bNotActive": obj.bNotActive = (java.math.BigDecimal) value; break;
      case "dExpiryDate": obj.dExpiryDate = (java.util.Date) value; break;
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
      case "btk_Object": obj.btk_Object = (List<Object>) value; break;
      default: throw new ApplicationRuntimeException(String.format("Setter for attribute %s not found.", attribute));
    }
  }
  
  public Demo_Lesson3Reference_live(){}
  public Demo_Lesson3Reference_live(PersistenceObject object){}
  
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
      return new Demo_Lesson3Reference_live(object);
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
