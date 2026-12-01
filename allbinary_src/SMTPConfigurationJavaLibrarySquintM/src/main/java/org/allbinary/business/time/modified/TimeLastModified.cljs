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
;; package org.allbinary.business.time.modified

(ns TimeLastModified (:require-macros [JR]))

(JR/register 'TimeLastModified 'Time '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_1_oLjava_lang_String_ [this p_time]
  (let [ l_time (volatile! p_time)]
        (Time/jinit_1 this (java.lang.Long/parseLong @l_time)) (jinitfields this))
  this)

(declare jinit_1_oLjava_lang_String_ jinit_1_oJ)
(defn jinit_1 [& jargs]
  (JR/overload "jinit_1" [["Ljava/lang/String;" jinit_1_oLjava_lang_String_]["J" jinit_1_oJ]] (rest jargs) jargs))

(defn jnew_1 [p_time ]
  (let [o (JR/alloc 'TimeLastModified)] (jinit_1 o p_time) o))

    
(defn jinit_1_oJ [this p_time]
  (let [ l_time (volatile! p_time)]
        (Time/jinit_1 this @l_time) (jinitfields this))
  this)



