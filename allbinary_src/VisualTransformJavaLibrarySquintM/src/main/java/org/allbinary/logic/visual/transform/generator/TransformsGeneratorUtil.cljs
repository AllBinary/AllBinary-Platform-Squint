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

(ns TransformsGeneratorUtil (:require-macros [JR]))

(JR/register 'TransformsGeneratorUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (TransformsGeneratorUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (TransformsGeneratorUtil/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'TransformsGeneratorUtil)] (jinit_0 o) o))

    
(defn jm_generateComponentsFromObjectConfig_3 [this p_abeClientInformation p_transformInfoInterface p_group]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_transformInfoInterface (volatile! p_transformInfoInterface) l_group (volatile! p_group) l_transformInfoObjectConfigInterface (volatile! nil) l_result (volatile! nil)]
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Started Group: ") (JR/s @l_group)) this "generateComponentsFromObjectConfig(2)")))
        (vreset! l_transformInfoObjectConfigInterface (JR/invoke @l_transformInfoInterface :jm_getObjectConfigInterface_0))
        (vreset! l_result (JR/invoke this :jm_generateComponentsFromObjectConfig_4 @l_abeClientInformation @l_transformInfoObjectConfigInterface @l_transformInfoInterface @l_group))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "End Group: ") (JR/s @l_group)) this "generateComponentsFromObjectConfig(2)")))
        @l_result))
(JR/signature 'TransformsGeneratorUtil :jm_generateComponentsFromObjectConfig_3 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;Ljava/lang/String;" 'jm_generateComponentsFromObjectConfig_3)

    
(defn jm_generateComponentsFromObjectConfig_4 [this p_abeClientInformation p_transformInfoObjectConfigInterface p_transformInfoInterface p_group]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_transformInfoObjectConfigInterface (volatile! p_transformInfoObjectConfigInterface) l_transformInfoInterface (volatile! p_transformInfoInterface) l_group (volatile! p_group) l_transformInfoObjectConfigComponentVector (volatile! nil) l_stringBuffer (volatile! nil) l_size (volatile! nil) l_transformInfoObjectConfigComponent (volatile! nil) l_index (volatile! nil)]
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Started Group: ") (JR/s @l_group)) this "generateComponentsFromObjectConfig()")))
        (vreset! l_transformInfoObjectConfigComponentVector (JR/invoke @l_transformInfoObjectConfigInterface :jm_getTransformsGroup_1 @l_group))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 "Processing ")
            (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke @l_transformInfoObjectConfigComponentVector :jm_size_0))
            (JR/invoke @l_stringBuffer :jm_append_1 " Components Group: ")
            (JR/invoke @l_stringBuffer :jm_append_1 @l_group)
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "generateComponentsFromObjectConfig()")))
        (if (< (JR/invoke @l_transformInfoObjectConfigComponentVector :jm_size_0) 1)
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "No Pages Generated For Template."))))
        (vreset! l_size (JR/invoke @l_transformInfoObjectConfigComponentVector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_transformInfoObjectConfigComponent (JR/invoke @l_transformInfoObjectConfigComponentVector :jm_get_1 @l_index))
            (JR/invoke (JR/scall 'TransformGeneratorUtil :jm_getInstance_0) :jm_generate_3 @l_abeClientInformation @l_transformInfoObjectConfigComponent @l_transformInfoInterface)))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Done Group: ") (JR/s @l_group)) this "generateComponentsFromObjectConfig()")))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "<!-- Generated all template views successfully for View: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_transformInfoInterface :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "-->")
        (JR/to-string-of @l_stringBuffer)))
(JR/signature 'TransformsGeneratorUtil :jm_generateComponentsFromObjectConfig_4 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Lorg/allbinary/logic/visual/transform/info/objectConfig/TransformInfoObjectConfigInterface;Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;Ljava/lang/String;" 'jm_generateComponentsFromObjectConfig_4)



