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
;; package org.allbinary.logic.util.queue

(ns BasicQueue (:require-macros [JR]))

(JR/register 'BasicQueue nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :queueVector nil)
    (JR/fset this :lockObject (JR/jvm-new java.lang.Object))
    (JR/fset this :queueVector (BasicArrayListD/jnew_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'BasicQueue)] (jinit_0 o) o))

    
(defn jm_offer_1 [this p_anyType]
  (let [ l_anyType p_anyType](JR/method
        (JR/locking (JR/fget this :lockObject)
            (JR/invoke (JR/fget this :queueVector) :jm_add_1 l_anyType)
            (JR/jreturn true)))))
(JR/signature 'BasicQueue :jm_offer_1 "Ljava/lang/Object;" 'jm_offer_1)

    
(defn jm_remove_1 [this p_anyType]
  (let [ l_anyType p_anyType]
        (JR/locking (JR/fget this :lockObject)
            (JR/invoke (JR/fget this :queueVector) :jm_remove_1 l_anyType))))
(JR/signature 'BasicQueue :jm_remove_1 "Ljava/lang/Object;" 'jm_remove_1)

    
(defn jm_removeLast_0 [this]
  (let [ l_anyType (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (vreset! l_anyType (JR/invoke (JR/fget this :queueVector) :jm_get_1 (int (JR/unchecked-subtract (JR/invoke (JR/fget this :queueVector) :jm_size_0) 1))))
            (JR/invoke (JR/fget this :queueVector) :jm_remove_1 @l_anyType)
            (JR/jreturn @l_anyType)))))



