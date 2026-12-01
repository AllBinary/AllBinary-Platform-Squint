;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
;; 
;; By agreeing to this license you and any business entity you represent are
;; legally bound to the AllBinary Open License Version 1 legal agreement.
;; 
;; You may obtain the AllBinary Open License Version 1 legal agreement from
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository.
;; 
;; Created By: Travis Berthelot
;;  
;; Generated Code Do Not Modify
;; package org.allbinary.logic.visual.transform.info

(ns TransformInfo (:require-macros [JR]))

(JR/register 'TransformInfo nil '[TransformInfoInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :abeClientInformation nil)
  (JR/fdefault this :isChild false)
  (JR/fdefault this :name nil)
  (JR/fdefault this :storeName nil)
  (JR/fdefault this :objectFileName nil)
  (JR/fdefault this :anyType nil)
  (JR/fdefault this :objectConfigFileName nil)
  (JR/fdefault this :objectConfigInterface nil)
  (JR/fdefault this :template nil)
  (JR/fdefault this :templateFileName nil)
  (JR/fdefault this :dataFileName nil)
  (JR/fdefault this :data nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :abeClientInformation (JR/scall 'ServiceClientInformationInterfaceFactory :jm_getInstance_0))
    (JR/fset this :isChild false)
    (JR/fset this :data (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'TransformInfo)] (jinit_0 o) o))

    
(defn jinit_1 [this p_name]
  (let [ l_name (volatile! p_name)]
    nil (jinitfields this)
        (JR/invoke this :jm_setName_1 @l_name))
  this)

(defn jnew_1 [p_name ]
  (let [o (JR/alloc 'TransformInfo)] (jinit_1 o p_name) o))

    
(defn jinit_5 [this p_name p_objectFileName p_objectConfigFileName p_templateFileName p_dataFileName]
  (let [ l_name (volatile! p_name) l_objectFileName (volatile! p_objectFileName) l_objectConfigFileName (volatile! p_objectConfigFileName) l_templateFileName (volatile! p_templateFileName) l_dataFileName (volatile! p_dataFileName)]
    nil (jinitfields this)
        (JR/invoke this :jm_setName_1 @l_name)
        (JR/invoke this :jm_setObjectFile_1 @l_objectFileName)
        (JR/invoke this :jm_setObjectConfigFile_1 @l_objectConfigFileName)
        (JR/invoke this :jm_setTemplateFile_1 @l_templateFileName)
        (JR/invoke this :jm_setDataFile_1 @l_dataFileName))
  this)

(defn jnew_5 [p_name p_objectFileName p_objectConfigFileName p_templateFileName p_dataFileName ]
  (let [o (JR/alloc 'TransformInfo)] (jinit_5 o p_name p_objectFileName p_objectConfigFileName p_templateFileName p_dataFileName) o))

    
(defn jm_override_1 [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap) l_transformInfoData (volatile! nil) l_stringValidationUtil (volatile! nil) l_aName (volatile! nil) l_stringBuffer (volatile! nil) l_aStoreName (volatile! nil) l_aObjectFileName (volatile! nil) l_fileAbPath (volatile! nil) l_aObject (volatile! nil) l_fileDataString (volatile! nil) l_objectConfigFileName (volatile! nil) l_type (volatile! nil) l_aTemplateFileName (volatile! nil) l_aTemplate (volatile! nil) l_aDataFileName (volatile! nil) l_aData (volatile! nil)]
        (vreset! l_transformInfoData (JR/scall 'TransformInfoData :jm_getInstance_0))
        (vreset! l_stringValidationUtil (JR/scall 'StringValidationUtil :jm_getInstance_0))
        (vreset! l_aName (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_transformInfoData :NAME)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isEmpty_1 @l_aName))
            (do
            (JR/fset this :name @l_aName)))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 "TransformInfo properties overridden for: ")
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getName_0))
            (JR/invoke @l_stringBuffer :jm_append_1 "\n properties: ")
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of @l_hashMap))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "override(HashMap hashMap)")))
        (vreset! l_aStoreName (JR/invoke @l_hashMap :jm_get_1 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isEmpty_1 @l_aStoreName))
            (do
            (JR/fset this :storeName @l_aStoreName)))
        (vreset! l_aObjectFileName (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_transformInfoData :OBJECTFILENAME)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isEmpty_1 @l_aObjectFileName))
            (do
            (JR/fset this :objectFileName @l_aObjectFileName)))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/scall 'URLGLOBALS :jm_getMainPath_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'FREEBLISKET_PATH_GLOBALS :jm_getInstance_0) :XSLPATH))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :storeName))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR))
        (vreset! l_fileAbPath (AbPath/jnew_2 (JR/to-string-of @l_stringBuffer) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
        (vreset! l_aObject (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_transformInfoData :OBJECT)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isEmpty_1 @l_aObject))
            (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "TransformInfo override view Object for: ") (JR/s (JR/invoke this :jm_getName_0))) this "override(HashMap hashMap)")))
            (vreset! l_fileDataString (JR/invoke (CryptFileReader/jnew_2 (JR/fget (JR/scall 'TransformInfoObjectData :jm_getInstance_0) :UNCRYPTED_EXTENSION) (JR/fget (JR/scall 'TransformInfoObjectData :jm_getInstance_0) :ENCRYPTED_EXTENSION)) :jm_get_1 (AbPath/jnew_2 (JR/to-string-of @l_fileAbPath) @l_aObject)))
            (if (some? @l_fileDataString)
                (do
                (JR/fset this :anyType @l_fileDataString)))))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isEmpty_1 (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_transformInfoData :OBJECTCONFIG))))
            (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "TransformInfo override ObjectConfig for: ") (JR/s (JR/invoke this :jm_getName_0))) this "override(HashMap hashMap)")))
            (JR/invoke this :jm_setObjectConfig_1 (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_transformInfoData :OBJECTCONFIG)))))
        (vreset! l_objectConfigFileName (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_transformInfoData :OBJECTCONFIGFILENAME)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isEmpty_1 @l_objectConfigFileName))
            (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "TransformInfo override ObjectConfig File for: ") (JR/s (JR/invoke this :jm_getName_0))) this "override(HashMap hashMap)")))
            (JR/invoke this :jm_setObjectConfigFile_1 @l_objectConfigFileName)))
        (vreset! l_type (JR/invoke @l_hashMap :jm_get_1 (JR/fget (JR/scall 'OutputTypeData :jm_getInstance_0) :NAME)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isEmpty_1 @l_type))
            (do
            (if (nil? (JR/invoke this :jm_getObjectConfigInterface_0))
                (do
                (JR/invoke this :jm_setObjectConfigInterface_1 (TransformInfoObjectConfig/jnew_1 this))))
            (JR/invoke (JR/invoke this :jm_getObjectConfigInterface_0) :jm_setOutputTypeName_1 @l_type)))
        (vreset! l_aTemplateFileName (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_transformInfoData :TEMPLATEFILENAME)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isEmpty_1 @l_aTemplateFileName))
            (do
            (JR/fset this :templateFileName @l_aTemplateFileName)))
        (vreset! l_aTemplate (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_transformInfoData :TEMPLATE)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isEmpty_1 @l_aTemplate))
            (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "TransformInfo override Template for: ") (JR/s (JR/invoke this :jm_getName_0))) this "override(HashMap hashMap)")))
            (vreset! l_fileDataString (JR/invoke (CryptFileReader/jnew_2 (JR/fget (JR/scall 'TransformInfoTemplateData :jm_getInstance_0) :UNCRYPTED_EXTENSION) (JR/fget (JR/scall 'TransformInfoTemplateData :jm_getInstance_0) :ENCRYPTED_EXTENSION)) :jm_get_1 (AbPath/jnew_2 (JR/to-string-of @l_fileAbPath) @l_aTemplate)))
            (if (not (JR/invoke @l_stringValidationUtil :jm_isEmpty_1 @l_fileDataString))
                (do
                (JR/fset this :template @l_fileDataString)))))
        (vreset! l_aDataFileName (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_transformInfoData :DATAFILENAME)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isEmpty_1 @l_aDataFileName))
            (do
            (JR/fset this :dataFileName @l_aDataFileName)))
        (vreset! l_aData (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_transformInfoData :DATA)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isEmpty_1 @l_aData))
            (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "TransformInfo override Data for: ") (JR/s (JR/invoke this :jm_getName_0))) this "override(HashMap hashMap)")))
            (vreset! l_fileDataString (JR/invoke (CryptFileReader/jnew_2 (JR/fget (JR/scall 'TransformInfoDataData :jm_getInstance_0) :UNCRYPTED_EXTENSION) (JR/fget (JR/scall 'TransformInfoDataData :jm_getInstance_0) :ENCRYPTED_EXTENSION)) :jm_get_1 (AbPath/jnew_2 (JR/to-string-of @l_fileAbPath) @l_aData)))
            (if (not (JR/invoke @l_stringValidationUtil :jm_isEmpty_1 @l_fileDataString))
                (do
                (JR/fset this :data @l_fileDataString)))))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 "Name: ")
            (JR/invoke @l_stringBuffer :jm_append_1 @l_aName)
            (JR/invoke @l_stringBuffer :jm_append_1 "\nTemp Object File: ")
            (JR/invoke @l_stringBuffer :jm_append_1 @l_aObject)
            (JR/invoke @l_stringBuffer :jm_append_1 "\nTemp Object Config File: ")
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/invoke this :jm_getObjectConfigFilePath_0)))
            (JR/invoke @l_stringBuffer :jm_append_1 "\nTemp Template File: ")
            (JR/invoke @l_stringBuffer :jm_append_1 @l_aTemplate)
            (JR/invoke @l_stringBuffer :jm_append_1 "\nTemp Data File: ")
            (JR/invoke @l_stringBuffer :jm_append_1 @l_aData)
            (JR/invoke @l_stringBuffer :jm_append_1 "\nStore Name: ")
            (JR/invoke @l_stringBuffer :jm_append_1 @l_aStoreName)
            (JR/invoke @l_stringBuffer :jm_append_1 "\nObjectFile: ")
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getObjectFile_0))
            (JR/invoke @l_stringBuffer :jm_append_1 "->TransformInfo")
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "TransformInfoInterface(HashMap)")))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORY))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/invoke this :jm_log_0) this "override")))))
(JR/signature 'TransformInfo :jm_override_1 "Ljava/util/HashMap;" 'jm_override_1)

    
(defn jm_log_0 [this]
  (let [ l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "Name: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :name))
        (JR/invoke @l_stringBuffer :jm_append_1 "\nObject File: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :objectFileName))
        (JR/invoke @l_stringBuffer :jm_append_1 "\nObject Config File Path: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getObjectConfigFile_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "\nTemplate File: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :templateFileName))
        (JR/invoke @l_stringBuffer :jm_append_1 "\nData File: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :dataFileName))
        (JR/invoke @l_stringBuffer :jm_append_1 "\nStore Name: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :storeName))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :NEW_LINE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getObjectFile_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "->TransformInfo")
        (JR/invoke @l_stringBuffer :jm_append_1 "TransformInfoInterface(HashMap)")
        (JR/to-string-of @l_stringBuffer)))

    
(defn jm_setName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :name @l_value)))
(JR/signature 'TransformInfo :jm_setName_1 "Ljava/lang/String;" 'jm_setName_1)

    
(defn jm_setStoreName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :storeName @l_value)))
(JR/signature 'TransformInfo :jm_setStoreName_1 "Ljava/lang/String;" 'jm_setStoreName_1)

    
(defn jm_getStoreName_0 [this]
  (let []
        (JR/fget this :storeName)))

    
(defn jm_setObject_1 [this p_anyType]
  (let [ l_anyType (volatile! p_anyType)]
        (JR/fset this :anyType @l_anyType)))
(JR/signature 'TransformInfo :jm_setObject_1 "Ljava/lang/Object;" 'jm_setObject_1)

    
(defn jm_setObjectFile_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :objectFileName @l_value)))
(JR/signature 'TransformInfo :jm_setObjectFile_1 "Ljava/lang/String;" 'jm_setObjectFile_1)

    
(defn jm_setTemplate_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :template @l_value)))
(JR/signature 'TransformInfo :jm_setTemplate_1 "Ljava/lang/String;" 'jm_setTemplate_1)

    
(defn jm_setTemplateFile_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :templateFileName @l_value)))
(JR/signature 'TransformInfo :jm_setTemplateFile_1 "Ljava/lang/String;" 'jm_setTemplateFile_1)

    
(defn jm_setObjectConfigFileName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :objectConfigFileName @l_value)))
(JR/signature 'TransformInfo :jm_setObjectConfigFileName_1 "Ljava/lang/String;" 'jm_setObjectConfigFileName_1)

    
(defn jm_setObjectConfigFile_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :objectConfigFileName @l_value)
        (JR/invoke this :jm_setObjectConfigInterface_1 (JR/invoke (JR/scall 'TransformInfoObjectConfigAndManipulatorFactory :jm_getInstance_0) :jm_getInstance_3 (JR/fget this :abeClientInformation) this (JR/invoke this :jm_getObjectConfigFilePath_0)))))
(JR/signature 'TransformInfo :jm_setObjectConfigFile_1 "Ljava/lang/String;" 'jm_setObjectConfigFile_1)

    
(defn jm_setObjectConfig_1 [this p_value]
  (let [ l_value (volatile! p_value) l_document (volatile! nil)]
        (vreset! l_document (JR/scall 'DomDocumentHelper :jm_create_1 @l_value))
        (JR/invoke this :jm_setObjectConfigInterface_1 (JR/invoke (JR/scall 'TransformInfoObjectConfigAndManipulatorFactory :jm_getInstance_0) :jm_getInstance_3 (JR/fget this :abeClientInformation) this @l_document))))
(JR/signature 'TransformInfo :jm_setObjectConfig_1 "Ljava/lang/String;" 'jm_setObjectConfig_1)

    
(defn jm_setDataFile_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :dataFileName @l_value)))
(JR/signature 'TransformInfo :jm_setDataFile_1 "Ljava/lang/String;" 'jm_setDataFile_1)

    
(defn jm_setData_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :data @l_value)))
(JR/signature 'TransformInfo :jm_setData_1 "Ljava/lang/String;" 'jm_setData_1)

    
(defn jm_getName_0 [this]
  (let []
        (JR/fget this :name)))

    
(defn jm_getObject_0 [this]
  (let []
        (JR/fget this :anyType)))

    
(defn jm_getObjectFile_0 [this]
  (let []
        (JR/fget this :objectFileName)))

    
(defn jm_getTemplate_0 [this]
  (let []
        (JR/fget this :template)))

    
(defn jm_getTemplateFile_0 [this]
  (let []
        (JR/fget this :templateFileName)))

    
(defn jm_getTemplateFilePath_0 [this]
  (let []
        (AbFilePath/jnew_1 (JR/invoke this :jm_getTemplateFile_0))))

    
(defn jm_getObjectConfigFilePath_0 [this]
  (let []
        (AbFilePath/jnew_1 (JR/invoke this :jm_getObjectConfigFile_0))))

    
(defn jm_getDataFilePath_0 [this]
  (let []
        (AbFilePath/jnew_1 (JR/invoke this :jm_getDataFile_0))))

    
(defn jm_getObjectConfigFile_0 [this]
  (let []
        (JR/fget this :objectConfigFileName)))

    
(defn jm_getData_0 [this]
  (let [ l_stringValidationUtil (volatile! nil) l_dataFileString (volatile! nil) l_fileData (volatile! nil) l_e (volatile! nil) l_stringBuffer (volatile! nil)]
        (vreset! l_stringValidationUtil (JR/scall 'StringValidationUtil :jm_getInstance_0))
        (vreset! l_dataFileString (JR/invoke this :jm_getDataFile_0))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isEmpty_1 @l_dataFileString))
            (do
            (try (do
                (vreset! l_fileData (JR/invoke (CryptFileReader/jnew_2 (JR/fget (JR/scall 'TransformInfoDataData :jm_getInstance_0) :UNCRYPTED_EXTENSION) (JR/fget (JR/scall 'TransformInfoDataData :jm_getInstance_0) :ENCRYPTED_EXTENSION)) :jm_get_1 (JR/invoke this :jm_getDataFilePath_0)))
                (if (not (JR/invoke @l_stringValidationUtil :jm_isEmpty_1 (JR/fget this :data)))
                    (do
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                        (do
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Data File overriding existing data: ") (JR/s (JR/invoke this :jm_getDataFilePath_0))) this "getData()")))))
                (JR/fset this :data @l_fileData))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 (str (JR/s "Could Not Load Data from: ") (JR/s (JR/invoke this :jm_getDataFile_0))) this "getData()" @l_e)))) :else (throw jt)))))))
        (try (do
            (if (not (JR/invoke @l_stringValidationUtil :jm_isEmpty_1 (JR/fget this :data)))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Data: ") (JR/s (JR/scall 'XmlDocumentHelper :jm_toString_1 (JR/scall 'DomDocumentHelper :jm_create_1 (JR/fget this :data))))) this "getData()"))))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                    (do
                    (vreset! l_stringBuffer (StringMaker/jnew_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 "Name: ")
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :name))
                    (JR/invoke @l_stringBuffer :jm_append_1 "\nEmpty Data For: ")
                    (JR/invoke @l_stringBuffer :jm_append_1 @l_dataFileString)
                    (JR/invoke @l_stringBuffer :jm_append_1 "\nPath: ")
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/invoke this :jm_getDataFilePath_0) :jm_toFileSystemString_0))
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                        (do
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "getData()"))))))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (str (JR/s "Could Not Preview Data: ") (JR/s (JR/fget this :data))) this "getData()" @l_e)))) :else (throw jt)))))
        (JR/fget this :data)))

    
(defn jm_getDataDocument_0 [this]
  (let [ l_localData (volatile! nil) l_stringValidationUtil (volatile! nil) l_document (volatile! nil)]
        (vreset! l_localData (JR/invoke this :jm_getData_0))
        (vreset! l_stringValidationUtil (JR/scall 'StringValidationUtil :jm_getInstance_0))
        (if (JR/invoke @l_stringValidationUtil :jm_isEmpty_1 @l_localData)
            (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "No Data So Creating New Document" this "getDataDocument()")))
            (JR/scall 'DomDocumentHelper :jm_create_0))
            (do
            (vreset! l_document (JR/scall 'DomDocumentHelper :jm_create_1 @l_localData))
            @l_document))))

    
(defn jm_getDataFile_0 [this]
  (let []
        (JR/fget this :dataFileName)))

    
(defn jm_toHashMap_0 [this]
  (let [ l_transformInfoData (volatile! nil) l_hashMap (volatile! nil) l_calendar (volatile! nil) l_time (volatile! nil)]
        (vreset! l_transformInfoData (JR/scall 'TransformInfoData :jm_getInstance_0))
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget @l_transformInfoData :NAME) (JR/fget this :name))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME) (JR/fget this :storeName))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget @l_transformInfoData :OBJECTFILENAME) (JR/fget this :objectFileName))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget @l_transformInfoData :OBJECT) (JR/fget this :anyType))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget @l_transformInfoData :OBJECTCONFIGFILENAME) (JR/invoke this :jm_getObjectConfigFile_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget @l_transformInfoData :OBJECTCONFIG) (JR/scall 'Encoder :jm_encode_1 (JR/invoke (JR/to-string-of (JR/invoke this :jm_getObjectConfigInterface_0)) :jm_getBytes_0)))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget @l_transformInfoData :TEMPLATEFILENAME) (JR/fget this :templateFileName))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget @l_transformInfoData :TEMPLATE) (JR/fget this :template))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget @l_transformInfoData :DATAFILENAME) (JR/fget this :dataFileName))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget @l_transformInfoData :DATA) (JR/scall 'Encoder :jm_encode_1 (JR/invoke (JR/fget this :data) :jm_getBytes_0)))
        (vreset! l_calendar (java.util.Calendar/getInstance))
        (vreset! l_time (JR/new-string (JR/to-string-of (long (JR/invoke @l_calendar :jm_getTimeInMillis_0)))))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :LASTMODIFIED) @l_time)
        @l_hashMap))

    
(defn jm_toVector_0 [this]
  (let [ l_vector (volatile! nil) l_calendar (volatile! nil) l_time (volatile! nil)]
        (vreset! l_vector (BasicArrayListD/jnew_0))
        (JR/invoke @l_vector :jm_add_1 (JR/fget this :name))
        (JR/invoke @l_vector :jm_add_1 (JR/fget this :storeName))
        (JR/invoke @l_vector :jm_add_1 (JR/fget this :objectFileName))
        (JR/invoke @l_vector :jm_add_1 (JR/fget this :anyType))
        (JR/invoke @l_vector :jm_add_1 (JR/invoke this :jm_getObjectConfigFile_0))
        (JR/invoke @l_vector :jm_add_1 (JR/scall 'Encoder :jm_encode_1 (JR/invoke (JR/to-string-of (JR/invoke this :jm_getObjectConfigInterface_0)) :jm_getBytes_0)))
        (JR/invoke @l_vector :jm_add_1 (JR/fget this :templateFileName))
        (JR/invoke @l_vector :jm_add_1 (JR/fget this :template))
        (JR/invoke @l_vector :jm_add_1 (JR/fget this :dataFileName))
        (JR/invoke @l_vector :jm_add_1 (JR/scall 'Encoder :jm_encode_1 (JR/invoke (JR/fget this :data) :jm_getBytes_0)))
        (vreset! l_calendar (java.util.Calendar/getInstance))
        (vreset! l_time (JR/new-string (JR/to-string-of (long (JR/invoke @l_calendar :jm_getTimeInMillis_0)))))
        (JR/invoke @l_vector :jm_add_1 @l_time)
        (JR/invoke @l_vector :jm_add_1 @l_time)
        @l_vector))

    
(defn jm_getKey_0 [this]
  (let []
        (JR/invoke this :jm_getName_0)))

    
(defn jm_setChild_0 [this]
  (let []
        (JR/fset this :isChild true)))

    
(defn jm_isChild_0 [this]
  (let []
        (JR/fget this :isChild)))

    
(defn jm_getObjectConfigInterface_0 [this]
  (let []
        (JR/fget this :objectConfigInterface)))

    
(defn jm_setObjectConfigInterface_1 [this p_objectConfigInterface]
  (let [ l_objectConfigInterface (volatile! p_objectConfigInterface)]
        (JR/fset this :objectConfigInterface @l_objectConfigInterface)))
(JR/signature 'TransformInfo :jm_setObjectConfigInterface_1 "Lorg/allbinary/logic/visual/transform/info/objectConfig/TransformInfoObjectConfigInterface;" 'jm_setObjectConfigInterface_1)



