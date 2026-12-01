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
;; package tags.transform.info

(ns TransformInfoTag (:require-macros [JR]))

(JR/register 'TransformInfoTag 'ModifyTag '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :name nil)
  (JR/fdefault this :storeName nil)
  (JR/fdefault this :objectFile nil)
  (JR/fdefault this :anyType nil)
  (JR/fdefault this :objectConfigFile nil)
  (JR/fdefault this :objectConfig nil)
  (JR/fdefault this :templateFile nil)
  (JR/fdefault this :template nil)
  (JR/fdefault this :dataFile nil)
  (JR/fdefault this :data nil)
  (JR/fdefault this :type nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
        (ModifyTag/jinit_1 this (TransformInfoRequestHelperFactory/jnew_0)) (jinitfields this))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'TransformInfoTag)] (jinit_0 o) o))

    
(defn jinit_1 [this p_tagHelperFactoryInterface]
  (let [ l_tagHelperFactoryInterface (volatile! p_tagHelperFactoryInterface)]
        (ModifyTag/jinit_1 this @l_tagHelperFactoryInterface) (jinitfields this))
  this)

(defn jnew_1 [p_tagHelperFactoryInterface ]
  (let [o (JR/alloc 'TransformInfoTag)] (jinit_1 o p_tagHelperFactoryInterface) o))

    
(defn jm_setName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :name @l_value)
        (JR/invoke (JR/invoke this :jm_getPropertiesHashMap_0) :jm_put_2 (JR/fget (JR/scall 'TransformInfoData :jm_getInstance_0) :NAME) (JR/fget this :name))))
(JR/signature 'TransformInfoTag :jm_setName_1 "Ljava/lang/String;" 'jm_setName_1)

    
(defn jm_setStoreName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :storeName @l_value)
        (JR/invoke (JR/invoke this :jm_getPropertiesHashMap_0) :jm_put_2 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME) (JR/fget this :storeName))))
(JR/signature 'TransformInfoTag :jm_setStoreName_1 "Ljava/lang/String;" 'jm_setStoreName_1)

    
(defn jm_setObjectFile_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :objectFile @l_value)
        (JR/invoke (JR/invoke this :jm_getPropertiesHashMap_0) :jm_put_2 (JR/fget (JR/scall 'TransformInfoData :jm_getInstance_0) :OBJECTFILENAME) (JR/fget this :objectFile))))
(JR/signature 'TransformInfoTag :jm_setObjectFile_1 "Ljava/lang/String;" 'jm_setObjectFile_1)

    
(defn jm_setObject_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :anyType @l_value)
        (JR/invoke (JR/invoke this :jm_getPropertiesHashMap_0) :jm_put_2 (JR/fget (JR/scall 'TransformInfoData :jm_getInstance_0) :OBJECT) (JR/fget this :anyType))))
(JR/signature 'TransformInfoTag :jm_setObject_1 "Ljava/lang/String;" 'jm_setObject_1)

    
(defn jm_setTemplateFile_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :templateFile @l_value)
        (JR/invoke (JR/invoke this :jm_getPropertiesHashMap_0) :jm_put_2 (JR/fget (JR/scall 'TransformInfoData :jm_getInstance_0) :TEMPLATEFILENAME) (JR/fget this :templateFile))))
(JR/signature 'TransformInfoTag :jm_setTemplateFile_1 "Ljava/lang/String;" 'jm_setTemplateFile_1)

    
(defn jm_setTemplate_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :template @l_value)
        (JR/invoke (JR/invoke this :jm_getPropertiesHashMap_0) :jm_put_2 (JR/fget (JR/scall 'TransformInfoData :jm_getInstance_0) :TEMPLATE) (JR/fget this :template))))
(JR/signature 'TransformInfoTag :jm_setTemplate_1 "Ljava/lang/String;" 'jm_setTemplate_1)

    
(defn jm_setDataFile_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :dataFile @l_value)
        (JR/invoke (JR/invoke this :jm_getPropertiesHashMap_0) :jm_put_2 (JR/fget (JR/scall 'TransformInfoData :jm_getInstance_0) :DATAFILENAME) (JR/fget this :dataFile))))
(JR/signature 'TransformInfoTag :jm_setDataFile_1 "Ljava/lang/String;" 'jm_setDataFile_1)

    
(defn jm_setData_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :data @l_value)
        (JR/invoke (JR/invoke this :jm_getPropertiesHashMap_0) :jm_put_2 (JR/fget (JR/scall 'TransformInfoData :jm_getInstance_0) :DATA) (JR/fget this :data))))
(JR/signature 'TransformInfoTag :jm_setData_1 "Ljava/lang/String;" 'jm_setData_1)

    
(defn jm_setObjectConfigFile_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :objectConfigFile @l_value)
        (JR/invoke (JR/invoke this :jm_getPropertiesHashMap_0) :jm_put_2 (JR/fget (JR/scall 'TransformInfoData :jm_getInstance_0) :OBJECTCONFIGFILENAME) (JR/fget this :objectConfigFile))))
(JR/signature 'TransformInfoTag :jm_setObjectConfigFile_1 "Ljava/lang/String;" 'jm_setObjectConfigFile_1)

    
(defn jm_setObjectConfig_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :objectConfig @l_value)
        (JR/invoke (JR/invoke this :jm_getPropertiesHashMap_0) :jm_put_2 (JR/fget (JR/scall 'TransformInfoData :jm_getInstance_0) :OBJECTCONFIG) (JR/fget this :objectConfig))))
(JR/signature 'TransformInfoTag :jm_setObjectConfig_1 "Ljava/lang/String;" 'jm_setObjectConfig_1)

    
(defn jm_setType_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :type @l_value)
        (JR/invoke (JR/invoke this :jm_getPropertiesHashMap_0) :jm_put_2 (JR/fget (JR/scall 'OutputTypeData :jm_getInstance_0) :NAME) (JR/fget this :type))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAG))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "TransformInfoTag type set: ") (JR/s (JR/fget this :type))) this "setType")))))
(JR/signature 'TransformInfoTag :jm_setType_1 "Ljava/lang/String;" 'jm_setType_1)

    
(defn jm_getName_0 [this]
  (let []
        (JR/fget this :name)))

    
(defn jm_getObjectFile_0 [this]
  (let []
        (JR/fget this :objectFile)))

    
(defn jm_doStartTag_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (JR/jreturn (JR/invoke-super 'ModifyTag this :jm_doStartTag_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/scall 'AbResponseHandler :jm_sendJspTagRedirect_2 (JR/fget this :pageContext) @l_e)
            (JR/jreturn (JR/sget 'TransformInfoTag "SKIP_BODY"))) :else (throw jt))))))))



