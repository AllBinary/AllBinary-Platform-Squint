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
;; package org.allbinary.logic.visual.transform.info.objectConfig.generator

(ns TransformInfoObjectConfigGeneratorFactory (:require-macros [JR]))

(JR/register 'TransformInfoObjectConfigGeneratorFactory nil '[TransformInfoObjectConfigGeneratorFactoryInterface])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (TransformInfoObjectConfigGeneratorFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (TransformInfoObjectConfigGeneratorFactory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'TransformInfoObjectConfigGeneratorFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_type (volatile! nil) l_commonStrings (volatile! nil)]
        (vreset! l_type (JR/invoke (JR/invoke @l_transformInfoInterface :jm_getObjectConfigInterface_0) :jm_getOutputTypeName_0))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Generating Instance for type: ") (JR/s @l_type)) this (JR/fget @l_commonStrings :GET_INSTANCE))))
        (if (or (or (nil? @l_type) (== (JR/invoke @l_type :jm_compareTo_1 (JR/fget (JR/scall 'InputOutputTypeData :jm_getInstance_0) :RESPONSE)) 0)) (JR/invoke @l_transformInfoInterface :jm_isChild_0))
            (do
            (BasicGenerator/jnew_0))
            (if (== (JR/invoke @l_type :jm_compareTo_1 (JR/fget (JR/scall 'InputOutputTypeData :jm_getInstance_0) :FILE)) 0)
            (do
            (StoreFileGenerator/jnew_1 @l_transformInfoInterface))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "No Such TransformInfoObjectConfigGenerator Type")))))))
(JR/signature 'TransformInfoObjectConfigGeneratorFactory :jm_getInstance_1 "Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;" 'jm_getInstance_1)



