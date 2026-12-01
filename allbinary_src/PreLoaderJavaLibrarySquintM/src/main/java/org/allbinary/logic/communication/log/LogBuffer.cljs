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
;; package org.allbinary.logic.communication.log

(ns LogBuffer (:require-macros [JR]))

(JR/register 'LogBuffer nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :logEntryVector nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/fset this :logEntryVector (BasicArrayListD/jnew_0)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'LogBuffer)] (jinit_0 o) o))

    
(defn jm_add_1 [this p_log]
  (let [ l_log (volatile! p_log)]
        (JR/invoke (JR/fget this :logEntryVector) :jm_add_1 @l_log)))
(JR/signature 'LogBuffer :jm_add_1 "Lorg/allbinary/logic/communication/log/Log;" 'jm_add_1)

    
(defn jm_logAll_0 [this]
  (let [ l_size (volatile! nil) l_log (volatile! nil) l_index (volatile! nil)]
        (vreset! l_size (JR/invoke (JR/fget this :logEntryVector) :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_log (JR/invoke (JR/fget this :logEntryVector) :jm_get_1 @l_index))
            (JR/invoke (JR/fget this :logUtil) :jm_putL_1 @l_log)))))



