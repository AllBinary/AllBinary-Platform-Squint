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
;; package org.allbinary.input.automation.module.generic

(ns CaptureWorkerUtil (:require-macros [JR]))

(JR/register 'CaptureWorkerUtil nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'CaptureWorkerUtil)] (jinit_0 o) o))

    
(defn jm_processProfileActionConditions_2 [p_vector p_frame]
  (let [this nil l_vector (volatile! p_vector) l_frame (volatile! p_frame) l_logUtil (volatile! nil) l_commonStrings (volatile! nil) l_size (volatile! nil) l_profileActionConditionInterface (volatile! nil) l_index (volatile! nil)]
        (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (JR/invoke @l_logUtil :jm_putF_3 (JR/fget @l_commonStrings :START) "CaptureWorkerUtil" "processProfileActionConditions")
        (vreset! l_size (JR/invoke @l_vector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_profileActionConditionInterface (JR/invoke @l_vector :jm_get_1 @l_index))
            (if (JR/invoke @l_profileActionConditionInterface :jm_shouldProcess_1 @l_frame)
                (do
                (JR/invoke @l_profileActionConditionInterface :jm_process_1 @l_frame))
                (do
                nil))))))



