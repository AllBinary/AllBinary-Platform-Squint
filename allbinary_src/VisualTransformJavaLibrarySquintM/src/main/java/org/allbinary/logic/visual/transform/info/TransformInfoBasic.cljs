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

;;Hack class should not exist
(ns TransformInfoBasic (:require-macros [JR]))

(JR/register 'TransformInfoBasic 'AbContext '[TransformInfoHttpInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :storeFrontInterface nil)
  this)

    
(defn jinit_3 [this p_storeFrontInterface p_propertiesHashMap p_pageContext]
  (let [ l_storeFrontInterface (volatile! p_storeFrontInterface) l_propertiesHashMap (volatile! p_propertiesHashMap) l_pageContext (volatile! p_pageContext)]
        (AbContext/jinit_2 this @l_propertiesHashMap @l_pageContext) (jinitfields this)
        (JR/fset this :storeFrontInterface @l_storeFrontInterface))
  this)

(defn jnew_3 [p_storeFrontInterface p_propertiesHashMap p_pageContext ]
  (let [o (JR/alloc 'TransformInfoBasic)] (jinit_3 o p_storeFrontInterface p_propertiesHashMap p_pageContext) o))

    
(defn jm_getStoreName_0 [this]
  (let []
        (JR/invoke (JR/fget this :storeFrontInterface) :jm_getName_0)))

    
(defn jm_log_0 [this]
  (let []
        (JR/fget (JR/fget this :commonStrings) :NOT_IMPLEMENTED)))

    
(defn jm_override_1 [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap)]
        nil))
(JR/signature 'TransformInfoBasic :jm_override_1 "Ljava/util/HashMap;" 'jm_override_1)

    
(defn jm_getName_0 [this]
  (let []
        nil))

    
(defn jm_getObjectFile_0 [this]
  (let []
        nil))

    
(defn jm_getObject_0 [this]
  (let []
        nil))

    
(defn jm_getObjectConfigInterface_0 [this]
  (let []
        nil))

    
(defn jm_setObjectConfigInterface_1 [this p_transformInfoObjectConfigInterface]
  (let [ l_transformInfoObjectConfigInterface (volatile! p_transformInfoObjectConfigInterface)]
        nil))
(JR/signature 'TransformInfoBasic :jm_setObjectConfigInterface_1 "Lorg/allbinary/logic/visual/transform/info/objectConfig/TransformInfoObjectConfigInterface;" 'jm_setObjectConfigInterface_1)

    
(defn jm_getTemplateFilePath_0 [this]
  (let []
        nil))

    
(defn jm_getTemplateFile_0 [this]
  (let []
        nil))

    
(defn jm_getTemplate_0 [this]
  (let []
        nil))

    
(defn jm_getDataFilePath_0 [this]
  (let []
        nil))

    
(defn jm_getDataFile_0 [this]
  (let []
        nil))

    
(defn jm_getDataDocument_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.Exception (JR/fget (JR/fget this :commonStrings) :NOT_IMPLEMENTED)))))

    
(defn jm_setName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        nil))
(JR/signature 'TransformInfoBasic :jm_setName_1 "Ljava/lang/String;" 'jm_setName_1)

    
(defn jm_setStoreName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        nil))
(JR/signature 'TransformInfoBasic :jm_setStoreName_1 "Ljava/lang/String;" 'jm_setStoreName_1)

    
(defn jm_setObjectFile_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        nil))
(JR/signature 'TransformInfoBasic :jm_setObjectFile_1 "Ljava/lang/String;" 'jm_setObjectFile_1)

    
(defn jm_setObject_1 [this p_anyType]
  (let [ l_anyType (volatile! p_anyType)]
        nil))
(JR/signature 'TransformInfoBasic :jm_setObject_1 "Ljava/lang/Object;" 'jm_setObject_1)

    
(defn jm_setObjectConfigFile_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        nil))
(JR/signature 'TransformInfoBasic :jm_setObjectConfigFile_1 "Ljava/lang/String;" 'jm_setObjectConfigFile_1)

    
(defn jm_setTemplateFile_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        nil))
(JR/signature 'TransformInfoBasic :jm_setTemplateFile_1 "Ljava/lang/String;" 'jm_setTemplateFile_1)

    
(defn jm_setTemplate_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        nil))
(JR/signature 'TransformInfoBasic :jm_setTemplate_1 "Ljava/lang/String;" 'jm_setTemplate_1)

    
(defn jm_setDataFile_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        nil))
(JR/signature 'TransformInfoBasic :jm_setDataFile_1 "Ljava/lang/String;" 'jm_setDataFile_1)

    
(defn jm_setData_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        nil))
(JR/signature 'TransformInfoBasic :jm_setData_1 "Ljava/lang/String;" 'jm_setData_1)

    
(defn jm_setChild_0 [this]
  (let []
        nil))

    
(defn jm_isChild_0 [this]
  (let []
        true))

    
(defn jm_getImportUriPath_0 [this]
  (let []
        nil))

    
(defn jm_setImportUriPath_1 [this p_importUriPath]
  (let [ l_importUriPath (volatile! p_importUriPath)]
        nil))
(JR/signature 'TransformInfoBasic :jm_setImportUriPath_1 "Ljava/lang/String;" 'jm_setImportUriPath_1)

    
(defn jm_getKey_0 [this]
  (let []
        nil))

    
(defn jm_toVector_0 [this]
  (let []
        nil))

    
(defn jm_toHashMap_0 [this]
  (let []
        nil))

    
(defn jm_getWeblisketSession_0 [this]
  (let []
        (JR/invoke-super 'AbContext this :jm_getWeblisketSession_0)))

    
(defn jm_getPageContext_0 [this]
  (let []
        (JR/invoke-super 'AbContext this :jm_getPageContext_0)))

    
(defn jm_getPropertiesHashMap_0 [this]
  (let []
        (JR/invoke-super 'AbContext this :jm_getPropertiesHashMap_0)))



