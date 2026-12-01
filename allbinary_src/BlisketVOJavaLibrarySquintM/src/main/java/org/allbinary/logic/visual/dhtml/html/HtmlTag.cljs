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
;; package org.allbinary.logic.visual.dhtml.html

(ns HtmlTag (:require-macros [JR]))

(JR/register 'HtmlTag nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :otherAttributes nil)
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/fset this :otherAttributes (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'HtmlTag)] (jinit_0 o) o))

    
(defn jm_addAttribute_2 [this p_key p_value]
  (let [ l_key (volatile! p_key) l_value (volatile! p_value)]
        (JR/invoke (JR/fget this :otherAttributes) :jm_put_2 @l_key @l_value)))
(JR/signature 'HtmlTag :jm_addAttribute_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_addAttribute_2)



