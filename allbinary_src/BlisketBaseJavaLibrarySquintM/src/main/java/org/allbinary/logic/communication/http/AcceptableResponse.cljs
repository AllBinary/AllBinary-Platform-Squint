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

(ns AcceptableResponse (:require-macros [JR]))

(JR/register 'AcceptableResponse nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_3 [this p_candidate p_tagName p_index]
  (let [ l_candidate (volatile! p_candidate) l_tagName (volatile! p_tagName) l_index (volatile! p_index) l_acceptableResponseUtil (volatile! nil)]
    nil (jinitfields this)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_tagName this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))
        (vreset! l_acceptableResponseUtil (JR/scall 'AcceptableResponseUtil :jm_getInstance_0))
        (JR/invoke (JR/fget @l_acceptableResponseUtil :candidateVector) :jm_addAt_2 @l_index @l_candidate)
        (JR/invoke (JR/fget @l_acceptableResponseUtil :tagNameVector) :jm_addAt_2 @l_index @l_tagName))
  this)

(defn jnew_3 [p_candidate p_tagName p_index ]
  (let [o (JR/alloc 'AcceptableResponse)] (jinit_3 o p_candidate p_tagName p_index) o))



