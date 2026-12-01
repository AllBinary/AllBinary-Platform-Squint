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
;; package tags.generic

(ns GenericViewTag (:require-macros [JR]))

(JR/register 'GenericViewTag 'TransformTag '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :output nil)
  (JR/fdefault this :file nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    (TransformTag/jinit_0 this) (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAG))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR)))))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'GenericViewTag)] (jinit_0 o) o))

    
(defn jm_setOutput_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :output @l_value)
        (JR/invoke (JR/invoke this :jm_getPropertiesHashMap_0) :jm_put_2 (JR/fget (JR/scall 'InputOutputTypeData :jm_getInstance_0) :NAME) (JR/fget this :output))))
(JR/signature 'GenericViewTag :jm_setOutput_1 "Ljava/lang/String;" 'jm_setOutput_1)

    
(defn jm_setFile_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :file @l_value)
        (JR/invoke (JR/invoke this :jm_getPropertiesHashMap_0) :jm_put_2 (JR/fget (JR/scall 'InputOutputTypeData :jm_getInstance_0) :FILE) (JR/fget this :file))))
(JR/signature 'GenericViewTag :jm_setFile_1 "Ljava/lang/String;" 'jm_setFile_1)



