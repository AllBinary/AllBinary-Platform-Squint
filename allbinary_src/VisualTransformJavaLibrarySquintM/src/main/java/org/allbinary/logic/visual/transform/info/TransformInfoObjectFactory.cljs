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

(ns TransformInfoObjectFactory (:require-macros [JR]))

(JR/register 'TransformInfoObjectFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (TransformInfoObjectFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (TransformInfoObjectFactory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'TransformInfoObjectFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_2 [this p_abeClientInformation p_transformInfoInterface]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_transformInfoInterface (volatile! p_transformInfoInterface) l_commonStrings (volatile! nil) l_params (volatile! nil) l_classes (volatile! nil) l_anyType (volatile! nil) l_stringBuffer (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORY))
                (do
                (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Creating View: ") (JR/s (JR/invoke @l_transformInfoInterface :jm_getName_0))) this (JR/fget @l_commonStrings :GET_INSTANCE))))
            (vreset! l_params (JR/anew "Object" 1 1))
            (vreset! l_classes (JR/anew "Object" 1 1))
            (JR/aset* @l_classes 0 (JR/class-literal 'TransformInfoInterface))
            (JR/aset* @l_params 0 @l_transformInfoInterface)
            (vreset! l_anyType (JR/invoke (JR/scall 'AbeFactory :jm_getInstance_0) :jm_getInstance_4 @l_abeClientInformation (JR/invoke @l_transformInfoInterface :jm_getObjectFile_0) @l_classes @l_params))
            (if (nil? @l_anyType)
                (do
                (if (some? @l_transformInfoInterface)
                    (do
                    (vreset! l_stringBuffer (StringMaker/jnew_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 "\nNo Such View Name: ")
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_transformInfoInterface :jm_getName_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 "\nNo Such View Object: ")
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_transformInfoInterface :jm_getObjectFile_0))
                    (JR/jthrow (JR/jvm-new java.lang.Exception (JR/to-string-of @l_stringBuffer))))
                    (do
                    (JR/jthrow (JR/jvm-new java.lang.Exception "No Such View Object since transformInfo is null"))))))
            (JR/jreturn @l_anyType))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (vreset! l_error "Failed To Get Instance: ")
            (if (some? @l_transformInfoInterface)
                (do
                (vreset! l_error (str (JR/s @l_error) (JR/s (JR/invoke @l_transformInfoInterface :jm_getName_0))))))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORYERROR))
                (do
                (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 @l_error this (JR/fget @l_commonStrings :GET_INSTANCE) @l_e)))
            (JR/jthrow @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed To Get Instance: ")
            (if (some? @l_transformInfoInterface)
                (do
                (vreset! l_error (str (JR/s @l_error) (JR/s (JR/invoke @l_transformInfoInterface :jm_getName_0))))))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORYERROR))
                (do
                (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 @l_error this (JR/fget @l_commonStrings :GET_INSTANCE) @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'TransformInfoObjectFactory :jm_getInstance_2 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;" 'jm_getInstance_2)



