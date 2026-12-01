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

(ns TransformInfoObjectConfigNoManipulationFactory (:require-macros [JR]))

(JR/register 'TransformInfoObjectConfigNoManipulationFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (TransformInfoObjectConfigNoManipulationFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (TransformInfoObjectConfigNoManipulationFactory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'TransformInfoObjectConfigNoManipulationFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_2 [this p_transformInfoInterface p_objectConfigFileAbPath]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_objectConfigFileAbPath (volatile! p_objectConfigFileAbPath) l_transformInfoObjectConfigData (volatile! nil) l_data (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_transformInfoObjectConfigData (JR/scall 'TransformInfoObjectConfigData :jm_getInstance_0))
            (vreset! l_data (JR/invoke (CryptFileReader/jnew_2 (JR/fget @l_transformInfoObjectConfigData :UNCRYPTED_EXTENSION) (JR/fget (JR/invoke @l_transformInfoObjectConfigData :jm_getInstance_0) :ENCRYPTED_EXTENSION)) :jm_get_1 @l_objectConfigFileAbPath))
            (JR/jreturn (TransformInfoObjectConfig/jnew_2 @l_transformInfoInterface (JR/scall 'DomDocumentHelper :jm_create_1 @l_data))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Could Not Load Object Config" this (JR/fget @l_commonStrings :GET_INSTANCE) @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'TransformInfoObjectConfigNoManipulationFactory :jm_getInstance_2 "Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;Lorg/allbinary/logic/io/path/AbPath;" 'jm_getInstance_2)



