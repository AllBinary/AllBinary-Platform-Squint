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
;; package org.allbinary.input.motion.button

(ns TouchButtonVisitor (:require-macros [JR]))

(JR/register 'TouchButtonVisitor nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'TouchButtonVisitor)] (jinit_0 o) o))

    
(defn jm_process_2 [this p_touchButtonInput p_string]
  (let [ l_touchButtonInput (volatile! p_touchButtonInput) l_string (volatile! p_string)]
        nil))
(JR/signature 'TouchButtonVisitor :jm_process_2 "Lorg/allbinary/input/motion/button/TouchButtonInput;Ljava/lang/String;" 'jm_process_2)



