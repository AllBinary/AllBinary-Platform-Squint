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
;; package org.allbinary.logic.communication.http

(ns AcceptableResponseUtil (:require-macros [JR]))

(JR/register 'AcceptableResponseUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (AcceptableResponseUtil/jnew_0))
    (let []
        (JR/invoke (JR/scall 'TsUtil :jm_getInstance_0) :jm_hashCode_1 (JR/fget (JR/scall 'AcceptableResponseFactory :jm_getInstance_0) :HTML)))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :candidateVector nil)
  (JR/fdefault this :tagNameVector nil)
    (JR/fset this :candidateVector (BasicArrayListD/jnew_0))
    (JR/fset this :tagNameVector (BasicArrayListD/jnew_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'AcceptableResponseUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (AcceptableResponseUtil/jstatic_instance)))

    
    
(defn jm_get_1 [this p_index]
  (let [ l_index (volatile! p_index)]
        (JR/invoke (JR/fget this :candidateVector) :jm_get_1 @l_index)))
(JR/signature 'AcceptableResponseUtil :jm_get_1 "I" 'jm_get_1)

    
(defn jm_getTagName_1 [this p_index]
  (let [ l_index (volatile! p_index)]
        (JR/invoke (JR/fget this :tagNameVector) :jm_get_1 @l_index)))
(JR/signature 'AcceptableResponseUtil :jm_getTagName_1 "I" 'jm_getTagName_1)

    
(defn jm_size_0 [this]
  (let []
        (JR/invoke (JR/fget this :candidateVector) :jm_size_0)))



