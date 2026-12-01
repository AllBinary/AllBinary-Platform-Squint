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
;; package org.allbinary.logic.visual.transform.info.objectConfig

(ns TransformInfoObjectConfigAndManipulatorFactory (:require-macros [JR]))

(JR/register 'TransformInfoObjectConfigAndManipulatorFactory 'TransformInfoObjectConfigAndManipulatorFactoryBase '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (TransformInfoObjectConfigAndManipulatorFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (TransformInfoObjectConfigAndManipulatorFactory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    (TransformInfoObjectConfigAndManipulatorFactoryBase/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'TransformInfoObjectConfigAndManipulatorFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_3_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Lorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_allbinary_logic_io_path_AbPath_ [this p_abeClientInformation p_transformInfoInterface p_objectConfigFileAbPath]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_transformInfoInterface (volatile! p_transformInfoInterface) l_objectConfigFileAbPath (volatile! p_objectConfigFileAbPath) l_data (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_data (JR/invoke (CryptFileReader/jnew_2 (JR/fget (JR/scall 'TransformInfoObjectConfigData :jm_getInstance_0) :UNCRYPTED_EXTENSION) (JR/fget (JR/scall 'TransformInfoObjectConfigData :jm_getInstance_0) :ENCRYPTED_EXTENSION)) :jm_get_1 @l_objectConfigFileAbPath))
            (JR/jreturn (JR/invoke this :jm_getInstance_3 @l_abeClientInformation @l_transformInfoInterface (JR/scall 'DomDocumentHelper :jm_create_1 @l_data))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Could Not Load Object Config" (TransformInfoObjectConfigAndManipulatorFactory/jm_getInstance_0) (JR/fget (JR/fget this :commonStrings) :GET_INSTANCE) @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'TransformInfoObjectConfigAndManipulatorFactory :jm_getInstance_3 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;Lorg/allbinary/logic/io/path/AbPath;" 'jm_getInstance_3_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Lorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_allbinary_logic_io_path_AbPath_)

(declare jm_getInstance_3_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Lorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_allbinary_logic_io_path_AbPath_ jm_getInstance_3_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Lorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_w3c_dom_Document_)
(defn jm_getInstance_3 [& jargs]
  (JR/overload "jm_getInstance_3" [["Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;Lorg/allbinary/logic/io/path/AbPath;" jm_getInstance_3_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Lorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_allbinary_logic_io_path_AbPath_]["Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;Lorg/w3c/dom/Document;" jm_getInstance_3_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Lorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_w3c_dom_Document_]] (rest jargs) jargs))

    
(defn jm_getInstance_2 [this p_abeClientInformation p_transformInfoInterface]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_transformInfoInterface (volatile! p_transformInfoInterface) l_stringValidationUtil (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_stringValidationUtil (JR/scall 'StringValidationUtil :jm_getInstance_0))
            (if (and (some? @l_transformInfoInterface) (not (JR/invoke @l_stringValidationUtil :jm_isEmpty_1 (JR/invoke @l_transformInfoInterface :jm_getStoreName_0))))
                (do
                (JR/jreturn (GenericStoreTransformInfoObjectConfig/jnew_2 @l_abeClientInformation @l_transformInfoInterface)))
                (do
                (JR/jreturn (TransformInfoObjectConfig/jnew_1 @l_transformInfoInterface)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed To Get Instance: ")
            (if (some? @l_transformInfoInterface)
                (do
                (vreset! l_error (str (JR/s @l_error) (JR/s (JR/invoke @l_transformInfoInterface :jm_getName_0))))))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORYERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) (TransformInfoObjectConfigAndManipulatorFactory/jm_getInstance_0) (JR/fget (JR/fget this :commonStrings) :GET_INSTANCE) @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'TransformInfoObjectConfigAndManipulatorFactory :jm_getInstance_2 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;" 'jm_getInstance_2)

    
(defn jm_getInstance_3_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Lorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_w3c_dom_Document_ [this p_abeClientInformation p_transformInfoInterface p_document]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_transformInfoInterface (volatile! p_transformInfoInterface) l_document (volatile! p_document) l_stringValidationUtil (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_stringValidationUtil (JR/scall 'StringValidationUtil :jm_getInstance_0))
            (if (and (some? @l_transformInfoInterface) (not (JR/invoke @l_stringValidationUtil :jm_isEmpty_1 (JR/invoke @l_transformInfoInterface :jm_getStoreName_0))))
                (do
                (JR/jreturn (GenericStoreTransformInfoObjectConfig/jnew_3 @l_abeClientInformation @l_transformInfoInterface @l_document)))
                (do
                (JR/jreturn (TransformInfoObjectConfig/jnew_2 @l_transformInfoInterface @l_document)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed To Get Instance: ")
            (if (some? @l_transformInfoInterface)
                (do
                (vreset! l_error (str (JR/s @l_error) (JR/s (JR/invoke @l_transformInfoInterface :jm_getName_0))))))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORYERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) (TransformInfoObjectConfigAndManipulatorFactory/jm_getInstance_0) "getInstance(document)" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'TransformInfoObjectConfigAndManipulatorFactory :jm_getInstance_3 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;Lorg/w3c/dom/Document;" 'jm_getInstance_3_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Lorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_w3c_dom_Document_)



