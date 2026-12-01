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
;; package org.allbinary.logic.visual.transform

(ns TransformFactory (:require-macros [JR]))

(JR/register 'TransformFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (TransformFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (TransformFactory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'TransformFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_3_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Ljava_lang_String_Lorg_allbinary_logic_visual_transform_info_TransformInfoInterface_ [this p_abeClientInformation p_viewName p_ownerTransformInfoInterface]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_viewName (volatile! p_viewName) l_ownerTransformInfoInterface (volatile! p_ownerTransformInfoInterface) l_ownerTransformInfoHttpInterface (volatile! nil) l_transformInfoEntity (volatile! nil) l_transformInfoInterface (volatile! nil) l_anyType (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORY))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Creating Transform: ") (JR/s @l_viewName)) this (JR/fget (JR/fget this :commonStrings) :GET_INSTANCE))))
            (vreset! l_ownerTransformInfoHttpInterface @l_ownerTransformInfoInterface)
            (vreset! l_transformInfoEntity (JR/scall 'TransformInfoEntityBuilder :jm_getInstance_0))
            (vreset! l_transformInfoInterface (JR/invoke @l_transformInfoEntity :jm_get_3 @l_viewName (JR/invoke @l_ownerTransformInfoHttpInterface :jm_getPropertiesHashMap_0) (JR/invoke @l_ownerTransformInfoHttpInterface :jm_getPageContext_0)))
            (if (nil? @l_transformInfoInterface)
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "No Such View In DB: ") (JR/s @l_viewName))))))
            (JR/invoke @l_transformInfoInterface :jm_setChild_0)
            (vreset! l_anyType (JR/invoke (JR/scall 'TransformInfoObjectFactory :jm_getInstance_0) :jm_getInstance_2 @l_abeClientInformation @l_transformInfoInterface))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORY))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Created Transform: ") (JR/s @l_viewName)) this (JR/fget (JR/fget this :commonStrings) :GET_INSTANCE))))
            (JR/jreturn @l_anyType))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORYERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :GET_INSTANCE) @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'TransformFactory :jm_getInstance_3 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Ljava/lang/String;Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;" 'jm_getInstance_3_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Ljava_lang_String_Lorg_allbinary_logic_visual_transform_info_TransformInfoInterface_)

(declare jm_getInstance_3_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Ljava_lang_String_Lorg_allbinary_logic_visual_transform_info_TransformInfoInterface_ jm_getInstance_3_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Ljava_util_HashMap_Ljavax_servlet_jsp_PageContext_)
(defn jm_getInstance_3 [& jargs]
  (JR/overload "jm_getInstance_3" [["Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Ljava/lang/String;Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;" jm_getInstance_3_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Ljava_lang_String_Lorg_allbinary_logic_visual_transform_info_TransformInfoInterface_]["Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Ljava/util/HashMap;Ljavax/servlet/jsp/PageContext;" jm_getInstance_3_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Ljava_util_HashMap_Ljavax_servlet_jsp_PageContext_]] (rest jargs) jargs))

    
(defn jm_getInstance_3_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Ljava_util_HashMap_Ljavax_servlet_jsp_PageContext_ [this p_abeClientInformation p_propertiesHashMap p_pageContext]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_propertiesHashMap (volatile! p_propertiesHashMap) l_pageContext (volatile! p_pageContext) l_transformInfoData (volatile! nil) l_transformInfoEntity (volatile! nil) l_transformInfoInterface (volatile! nil) l_anyType (volatile! nil) l_stringBuffer (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_transformInfoData (JR/scall 'TransformInfoData :jm_getInstance_0))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORY))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Creating Transform: ") (JR/s (JR/invoke @l_propertiesHashMap :jm_get_1 (JR/fget @l_transformInfoData :NAME)))) this (JR/fget (JR/fget this :commonStrings) :GET_INSTANCE))))
            (vreset! l_transformInfoEntity (JR/scall 'TransformInfoEntityBuilder :jm_getInstance_0))
            (vreset! l_transformInfoInterface (JR/invoke @l_transformInfoEntity :jm_get_3 (JR/invoke @l_propertiesHashMap :jm_get_1 (JR/fget @l_transformInfoData :NAME)) @l_propertiesHashMap @l_pageContext))
            (if (some? @l_transformInfoInterface)
                (do
                (JR/invoke @l_transformInfoInterface :jm_override_1 @l_propertiesHashMap))
                (do
                (vreset! l_transformInfoInterface (JR/scall 'TransformInfoHttpFactory :jm_getInstance_2 @l_propertiesHashMap @l_pageContext))))
            (vreset! l_anyType (JR/invoke (JR/scall 'TransformInfoObjectFactory :jm_getInstance_0) :jm_getInstance_2 @l_abeClientInformation @l_transformInfoInterface))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORY))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Created Transform: ") (JR/s (JR/invoke @l_propertiesHashMap :jm_get_1 (JR/fget @l_transformInfoData :NAME)))) this (JR/fget (JR/fget this :commonStrings) :GET_INSTANCE))))
            (JR/jreturn @l_anyType))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORYERROR))
                (do
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "Failed To Get Instance: ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_propertiesHashMap :jm_get_1 (JR/fget (JR/scall 'TransformInfoData :jm_getInstance_0) :NAME)))
                (JR/invoke @l_stringBuffer :jm_append_1 "->TransformFactory")
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/to-string-of @l_stringBuffer) this (JR/fget (JR/fget this :commonStrings) :GET_INSTANCE) @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'TransformFactory :jm_getInstance_3 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Ljava/util/HashMap;Ljavax/servlet/jsp/PageContext;" 'jm_getInstance_3_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Ljava_util_HashMap_Ljavax_servlet_jsp_PageContext_)

    
(defn jm_getInstance_2 [this p_abeClientInformation p_transformInfoInterface]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_transformInfoInterface (volatile! p_transformInfoInterface) l_anyType (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORY))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Creating Transform: ") (JR/s (JR/invoke @l_transformInfoInterface :jm_getName_0))) this "getInstance(TransformInfoInterface)")))
            (vreset! l_anyType (JR/invoke (JR/scall 'TransformInfoObjectFactory :jm_getInstance_0) :jm_getInstance_2 @l_abeClientInformation @l_transformInfoInterface))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORY))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Created Transform: ") (JR/s (JR/invoke @l_transformInfoInterface :jm_getName_0))) this "getInstance(TransformInfoInterface)")))
            (JR/jreturn @l_anyType))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORYERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "getInstance(TransformInfoInterface)" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'TransformFactory :jm_getInstance_2 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;" 'jm_getInstance_2)



