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

(ns NewWorkFlowFactory (:require-macros [JR]))

(JR/register 'NewWorkFlowFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (NewWorkFlowFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (NewWorkFlowFactory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'NewWorkFlowFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_3 [this p_abeClientInformation p_hashMap p_pageContext]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_hashMap (volatile! p_hashMap) l_pageContext (volatile! p_pageContext) l_className (volatile! nil) l_params (volatile! nil) l_classes (volatile! nil) l_anyType (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_className (JR/invoke @l_hashMap :jm_get_1 (JR/sget 'DynamicObjectData "NAME")))
            (vreset! l_params (JR/anew "Object" 1 2))
            (vreset! l_classes (JR/anew "Object" 1 2))
            (JR/aset* @l_classes 0 (JR/class-name @l_hashMap))
            (JR/aset* @l_classes 1 (JR/invoke (JR/scall 'AbeFactory :jm_getInstance_0) :jm_getClass_2 @l_abeClientInformation "javax.servlet.jsp.PageContext"))
            (JR/aset* @l_params 0 @l_hashMap)
            (JR/aset* @l_params 1 @l_pageContext)
            (vreset! l_anyType (JR/invoke (JR/scall 'AbeFactory :jm_getInstance_0) :jm_getInstance_4 @l_abeClientInformation @l_className @l_classes @l_params))
            (JR/jreturn (WorkFlowWrapper/jnew_1 @l_anyType)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORYERROR))
                (do
                (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this "getInstance(HashMap)" @l_e)))
            (JR/jthrow @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORYERROR))
                (do
                (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this "getInstance(HashMap)" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'NewWorkFlowFactory :jm_getInstance_3 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Ljava/util/HashMap;Ljavax/servlet/jsp/PageContext;" 'jm_getInstance_3)

    
(defn jm_getInstance_2 [this p_abeClientInformation p_className]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_className (volatile! p_className) l_stringUtil (volatile! nil) l_anyType (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
            (if (and (some? @l_className) (not (== (JR/invoke @l_className :jm_compareTo_1 (JR/fget @l_stringUtil :EMPTY_STRING)) 0)))
                (do
                (vreset! l_anyType (JR/invoke (JR/scall 'AbeFactory :jm_getInstance_0) :jm_getInstance_4 @l_abeClientInformation @l_className nil nil))
                (JR/jreturn (WorkFlowWrapper/jnew_1 @l_anyType)))
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception "No WorkFlow ClassName")))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORYERROR))
                (do
                (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this (JR/fget @l_commonStrings :GET_INSTANCE) @l_e)))
            (JR/jthrow @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORYERROR))
                (do
                (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this (JR/fget @l_commonStrings :GET_INSTANCE) @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'NewWorkFlowFactory :jm_getInstance_2 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Ljava/lang/String;" 'jm_getInstance_2)



