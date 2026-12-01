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
;; package org.allbinary.logic.visual.transform.generator

(ns TransformGeneratorUtil (:require-macros [JR]))

(JR/register 'TransformGeneratorUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (TransformGeneratorUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (TransformGeneratorUtil/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'TransformGeneratorUtil)] (jinit_0 o) o))

    
(defn jm_generate_3_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Lorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_allbinary_logic_visual_transform_info_TransformInfoInterface_ [this p_abeClientInformation p_transformInfoInterface p_ownerTransformInfoInterface]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_transformInfoInterface (volatile! p_transformInfoInterface) l_ownerTransformInfoInterface (volatile! p_ownerTransformInfoInterface) l_componentInterface (volatile! nil) l_result (volatile! nil) l_httpTransformInfoInterface (volatile! nil) l_inputOutputTypeData (volatile! nil) l_e (volatile! nil)]
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Generating View: ") (JR/s (JR/invoke @l_transformInfoInterface :jm_getName_0))) this "generate()")))
            (vreset! l_componentInterface (JR/invoke (JR/scall 'TransformFactory :jm_getInstance_0) :jm_getInstance_3 @l_abeClientInformation (JR/invoke @l_transformInfoInterface :jm_getName_0) @l_ownerTransformInfoInterface))
            (vreset! l_result (JR/invoke @l_componentInterface :jm_view_0))
            (vreset! l_httpTransformInfoInterface (JR/invoke @l_componentInterface :jm_getTransformInfoInterface_0))
            (vreset! l_inputOutputTypeData (JR/scall 'InputOutputTypeData :jm_getInstance_0))
            (if (>= (JR/invoke @l_result :jm_indexOf_1 "<HTML>") 0)
                (do
                (JR/invoke (JR/invoke @l_httpTransformInfoInterface :jm_getPropertiesHashMap_0) :jm_put_2 (JR/fget @l_inputOutputTypeData :NAME) (JR/fget @l_inputOutputTypeData :DEFAULT)))
                (do
                (JR/invoke (JR/invoke @l_httpTransformInfoInterface :jm_getPropertiesHashMap_0) :jm_put_2 (JR/fget @l_inputOutputTypeData :NAME) (JR/fget @l_inputOutputTypeData :DEFAULT_FRAGMENT))))
            (JR/invoke (StoreFileGenerator/jnew_1 (JR/invoke @l_componentInterface :jm_getTransformInfoInterface_0)) :jm_process_1 @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to generate a view" this "generate()" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt)))))))
(JR/signature 'TransformGeneratorUtil :jm_generate_3 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;" 'jm_generate_3_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Lorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_allbinary_logic_visual_transform_info_TransformInfoInterface_)

(declare jm_generate_3_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Lorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_allbinary_logic_visual_transform_info_TransformInfoInterface_ jm_generate_3_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Lorg_allbinary_logic_visual_transform_info_TransformInfoDomNode_Lorg_allbinary_logic_visual_transform_info_TransformInfoInterface_)
(defn jm_generate_3 [& jargs]
  (JR/overload "jm_generate_3" [["Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;" jm_generate_3_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Lorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_allbinary_logic_visual_transform_info_TransformInfoInterface_]["Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Lorg/allbinary/logic/visual/transform/info/TransformInfoDomNode;Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;" jm_generate_3_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Lorg_allbinary_logic_visual_transform_info_TransformInfoDomNode_Lorg_allbinary_logic_visual_transform_info_TransformInfoInterface_]] (rest jargs) jargs))

    
(defn jm_generate_3_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Lorg_allbinary_logic_visual_transform_info_TransformInfoDomNode_Lorg_allbinary_logic_visual_transform_info_TransformInfoInterface_ [this p_abeClientInformation p_transformInfoDomNode p_ownerTransformInfoInterface]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_transformInfoDomNode (volatile! p_transformInfoDomNode) l_ownerTransformInfoInterface (volatile! p_ownerTransformInfoInterface)]
        (JR/invoke this :jm_generate_3 @l_abeClientInformation (JR/invoke @l_transformInfoDomNode :jm_getTransformInfoInterface_0) @l_ownerTransformInfoInterface)))
(JR/signature 'TransformGeneratorUtil :jm_generate_3 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Lorg/allbinary/logic/visual/transform/info/TransformInfoDomNode;Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;" 'jm_generate_3_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Lorg_allbinary_logic_visual_transform_info_TransformInfoDomNode_Lorg_allbinary_logic_visual_transform_info_TransformInfoInterface_)



