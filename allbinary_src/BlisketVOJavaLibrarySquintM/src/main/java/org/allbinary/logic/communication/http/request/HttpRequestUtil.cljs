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
;; package org.allbinary.logic.communication.http.request

(ns HttpRequestUtil (:require-macros [JR]))

(JR/register 'HttpRequestUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (HttpRequestUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (HttpRequestUtil/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'HttpRequestUtil)] (jinit_0 o) o))

    
(defn jm_getLastSeparatorIndex_1 [this p_requestPath]
  (let [ l_requestPath (volatile! p_requestPath) l_beginIndex (volatile! nil)]
        (vreset! l_beginIndex (JR/invoke @l_requestPath :jm_lastIndexOf_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR)))
        (if (< @l_beginIndex 0)
            (do
            (vreset! l_beginIndex (JR/invoke @l_requestPath :jm_lastIndexOf_1 "\\"))))
        @l_beginIndex))
(JR/signature 'HttpRequestUtil :jm_getLastSeparatorIndex_1 "Ljava/lang/String;" 'jm_getLastSeparatorIndex_1)

    
(defn jm_generateFileName_1 [this p_requestPath]
  (let [ l_requestPath (volatile! p_requestPath) l_beginIndex (volatile! nil)]
        (vreset! l_beginIndex (JR/invoke this :jm_getLastSeparatorIndex_1 @l_requestPath))
        (if (< @l_beginIndex 0)
            (do
            @l_requestPath)
            (do
            (JR/invoke @l_requestPath :jm_substring_1 (int (JR/unchecked-add @l_beginIndex 1)))))))
(JR/signature 'HttpRequestUtil :jm_generateFileName_1 "Ljava/lang/String;" 'jm_generateFileName_1)



