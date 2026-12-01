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
;; package org.allbinary.logic.visual.transform.template

(ns TransformTemplateFactory (:require-macros [JR]))

(JR/register 'TransformTemplateFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (TransformTemplateFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (TransformTemplateFactory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'TransformTemplateFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_4 [this p_abeClientInformation p_templateName p_propertiesHashMap p_pageContext]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_templateName (volatile! p_templateName) l_propertiesHashMap (volatile! p_propertiesHashMap) l_pageContext (volatile! p_pageContext) l_transformInfoEntity (volatile! nil) l_transformInfoInterface (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_transformInfoEntity (JR/scall 'TransformInfoEntityBuilder :jm_getInstance_0))
            (vreset! l_transformInfoInterface (JR/invoke @l_transformInfoEntity :jm_get_3 @l_templateName @l_propertiesHashMap @l_pageContext))
            (JR/jreturn (JR/invoke (JR/scall 'TransformInfoObjectFactory :jm_getInstance_0) :jm_getInstance_2 @l_abeClientInformation @l_transformInfoInterface)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed To Get Instance")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORYERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (str (JR/s (str (JR/s @l_error) (JR/s @l_templateName))) (JR/s "->TemplateFactory")) this "getInstance(viewName, HashMap, PageContext)" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'TransformTemplateFactory :jm_getInstance_4 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Ljava/lang/String;Ljava/util/HashMap;Ljavax/servlet/jsp/PageContext;" 'jm_getInstance_4)



