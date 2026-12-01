;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2025 AllBinary 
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

(ns TransformInfoObjectConfigAndManipulatorFactoryBase (:require-macros [JR]))

(JR/register 'TransformInfoObjectConfigAndManipulatorFactoryBase nil '[TransformInfoObjectConfigAndManipulatorFactoryInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :commonStrings nil)
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'TransformInfoObjectConfigAndManipulatorFactoryBase)] (jinit_0 o) o))

    
(defn jm_getInstance_3_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Lorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_allbinary_logic_io_path_AbPath_ [this p_abeClientInformation p_transformInfoInterface p_objectConfigFileAbPath]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_transformInfoInterface (volatile! p_transformInfoInterface) l_objectConfigFileAbPath (volatile! p_objectConfigFileAbPath)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'TransformInfoObjectConfigAndManipulatorFactoryBase :jm_getInstance_3 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;Lorg/allbinary/logic/io/path/AbPath;" 'jm_getInstance_3_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Lorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_allbinary_logic_io_path_AbPath_)

(declare jm_getInstance_3_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Lorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_allbinary_logic_io_path_AbPath_ jm_getInstance_3_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Lorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_w3c_dom_Document_)
(defn jm_getInstance_3 [& jargs]
  (JR/overload "jm_getInstance_3" [["Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;Lorg/allbinary/logic/io/path/AbPath;" jm_getInstance_3_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Lorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_allbinary_logic_io_path_AbPath_]["Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;Lorg/w3c/dom/Document;" jm_getInstance_3_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Lorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_w3c_dom_Document_]] (rest jargs) jargs))

    
(defn jm_getInstance_2 [this p_abeClientInformation p_transformInfoInterface]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_transformInfoInterface (volatile! p_transformInfoInterface)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'TransformInfoObjectConfigAndManipulatorFactoryBase :jm_getInstance_2 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;" 'jm_getInstance_2)

    
(defn jm_getInstance_3_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Lorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_w3c_dom_Document_ [this p_abeClientInformation p_transformInfoInterface p_document]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_transformInfoInterface (volatile! p_transformInfoInterface) l_document (volatile! p_document)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'TransformInfoObjectConfigAndManipulatorFactoryBase :jm_getInstance_3 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;Lorg/w3c/dom/Document;" 'jm_getInstance_3_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Lorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_w3c_dom_Document_)



