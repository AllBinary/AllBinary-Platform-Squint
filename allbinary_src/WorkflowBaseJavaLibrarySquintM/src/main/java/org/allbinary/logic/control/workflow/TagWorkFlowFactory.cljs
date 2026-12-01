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
;; package org.allbinary.logic.control.workflow

(ns TagWorkFlowFactory (:require-macros [JR]))

(JR/register 'TagWorkFlowFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (TagWorkFlowFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (TagWorkFlowFactory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'TagWorkFlowFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_3 [this p_abeClientInformation p_propertiesHashMap p_pageContext]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_propertiesHashMap (volatile! p_propertiesHashMap) l_pageContext (volatile! p_pageContext) l_workFlowClassName (volatile! nil) l_params (volatile! nil) l_classes (volatile! nil) l_stringBuffer (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_workFlowClassName (JR/invoke @l_propertiesHashMap :jm_get_1 (JR/sget 'DynamicObjectData "NAME")))
            (vreset! l_params (JR/anew "Object" 1 2))
            (vreset! l_classes (JR/anew "Object" 1 2))
            (JR/aset* @l_classes 0 (JR/class-name @l_propertiesHashMap))
            (JR/aset* @l_classes 1 (JR/invoke (JR/scall 'AbeFactory :jm_getInstance_0) :jm_getClass_2 @l_abeClientInformation "javax.servlet.jsp.PageContext"))
            (JR/aset* @l_params 0 @l_propertiesHashMap)
            (JR/aset* @l_params 1 @l_pageContext)
            (JR/jreturn (JR/invoke (JR/scall 'AbeFactory :jm_getInstance_0) :jm_getInstance_4 @l_abeClientInformation @l_workFlowClassName @l_classes @l_params)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORYERROR))
                (do
                (vreset! l_workFlowClassName (JR/invoke @l_propertiesHashMap :jm_get_1 (JR/sget 'DynamicObjectData "NAME")))
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "Failed To Get Instance: ")
                (JR/invoke @l_stringBuffer :jm_append_1 @l_workFlowClassName)
                (JR/invoke @l_stringBuffer :jm_append_1 "->")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/class-name (TagWorkFlowFactory/jstatic_instance)))
                (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/to-string-of @l_stringBuffer) this (JR/fget @l_commonStrings :GET_INSTANCE) @l_e)))
            (JR/jthrow @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORYERROR))
                (do
                (vreset! l_workFlowClassName (JR/invoke @l_propertiesHashMap :jm_get_1 (JR/sget 'DynamicObjectData "NAME")))
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "Failed To Get Instance: ")
                (JR/invoke @l_stringBuffer :jm_append_1 @l_workFlowClassName)
                (JR/invoke @l_stringBuffer :jm_append_1 "->")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/class-name (TagWorkFlowFactory/jstatic_instance)))
                (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/to-string-of @l_stringBuffer) this (JR/fget @l_commonStrings :GET_INSTANCE) @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'TagWorkFlowFactory :jm_getInstance_3 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Ljava/util/HashMap;Ljavax/servlet/jsp/PageContext;" 'jm_getInstance_3)



