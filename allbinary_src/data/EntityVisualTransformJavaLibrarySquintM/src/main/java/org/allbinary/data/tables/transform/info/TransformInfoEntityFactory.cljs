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
;; package org.allbinary.data.tables.transform.info

(ns TransformInfoEntityFactory (:require-macros [JR]))

(JR/register 'TransformInfoEntityFactory nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'TransformInfoEntityFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_3 [p_transformInfoObjectConfigGeneratorFactoryInterface p_transformInfoObjectConfigAndManipulatorFactoryInterface p_transformInfoFactoryInterface]
  (let [this nil l_transformInfoObjectConfigGeneratorFactoryInterface (volatile! p_transformInfoObjectConfigGeneratorFactoryInterface) l_transformInfoObjectConfigAndManipulatorFactoryInterface (volatile! p_transformInfoObjectConfigAndManipulatorFactoryInterface) l_transformInfoFactoryInterface (volatile! p_transformInfoFactoryInterface) l_logUtil (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)](JR/method
        (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
        (try (do
            (JR/jreturn (TransformInfoEntity/jnew_3 @l_transformInfoObjectConfigGeneratorFactoryInterface @l_transformInfoObjectConfigAndManipulatorFactoryInterface @l_transformInfoFactoryInterface)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :ENTITYFACTORYERROR))
                (do
                (JR/invoke @l_logUtil :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) "TransformInfoEntityFactory" (JR/fget @l_commonStrings :GET_INSTANCE) @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))



