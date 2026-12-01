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
;; package views.business.context.modules.storefront.customizer

(ns StoreCustomizerComponentUtil (:require-macros [JR]))

(JR/register 'StoreCustomizerComponentUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (StoreCustomizerComponentUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (StoreCustomizerComponentUtil/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'StoreCustomizerComponentUtil)] (jinit_0 o) o))

    
(defn jm_generate_2 [this p_abeClientInformation p_transformInfoInterface]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_transformInfoInterface (volatile! p_transformInfoInterface) l_customizerUtil (volatile! nil) l_allCustomizedViews (volatile! nil) l_size (volatile! nil) l_nextTransformInfoInterface (volatile! nil) l_allViewsToBeModified (volatile! nil) l_index (volatile! nil)]
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Generating Modified Views For: ") (JR/s (JR/invoke @l_transformInfoInterface :jm_getName_0))) this "generateModifiedViews()")))
        (vreset! l_customizerUtil (JR/scall 'CustomizerUtil :jm_getInstance_0))
        (vreset! l_allCustomizedViews (JR/invoke @l_customizerUtil :jm_getTransformInfoObjectConfigGroupComponentNodes_1 @l_transformInfoInterface))
        (vreset! l_size (JR/invoke @l_allCustomizedViews :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_nextTransformInfoInterface (JR/invoke @l_allCustomizedViews :jm_get_1 @l_index))
            (vreset! l_allViewsToBeModified (JR/invoke @l_customizerUtil :jm_getTransformInfoObjectConfigComponentNodesToCustomize_2 @l_transformInfoInterface @l_nextTransformInfoInterface))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "View or component that was modified by a Customizer: ") (JR/s (JR/invoke @l_nextTransformInfoInterface :jm_getName_0))) this "generateModifiedViews()")))
            (JR/invoke this :jm_generate_3 @l_abeClientInformation @l_transformInfoInterface @l_allViewsToBeModified)))
        (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
(JR/signature 'StoreCustomizerComponentUtil :jm_generate_2 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;" 'jm_generate_2)

    
(defn jm_generate_3 [this p_abeClientInformation p_transformInfoInterface p_allViewsToBeModifiedVector]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_transformInfoInterface (volatile! p_transformInfoInterface) l_allViewsToBeModifiedVector (volatile! p_allViewsToBeModifiedVector) l_customizerUtil (volatile! nil) l_size (volatile! nil) l_nextTransformInfoInterface (volatile! nil) l_specifiedTransformInfoInterface (volatile! nil) l_index (volatile! nil)]
        (vreset! l_customizerUtil (JR/scall 'CustomizerUtil :jm_getInstance_0))
        (vreset! l_size (JR/invoke @l_allViewsToBeModifiedVector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_nextTransformInfoInterface (JR/invoke @l_allViewsToBeModifiedVector :jm_get_1 @l_index))
            (vreset! l_specifiedTransformInfoInterface (JR/invoke @l_customizerUtil :jm_getTransformInfoInterfaceToCustomize_2 @l_transformInfoInterface @l_nextTransformInfoInterface))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Retrieved: ") (JR/s (JR/invoke @l_specifiedTransformInfoInterface :jm_getName_0))) this "generateModifiedViews()")))
            (JR/invoke (JR/scall 'TransformGeneratorUtil :jm_getInstance_0) :jm_generate_3 @l_abeClientInformation @l_nextTransformInfoInterface @l_specifiedTransformInfoInterface)))))
(JR/signature 'StoreCustomizerComponentUtil :jm_generate_3 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;Lorg/allbinary/util/BasicArrayList;" 'jm_generate_3)



