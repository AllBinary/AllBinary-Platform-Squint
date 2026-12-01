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
;; package org.allbinary.logic.visual.dhtml.html.input

(ns HtmlSubmitInput (:require-macros [JR]))

(JR/register 'HtmlSubmitInput 'HtmlValueInput '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_4 [this p_before p_name p_value p_after]
  (let [ l_before (volatile! p_before) l_name (volatile! p_name) l_value (volatile! p_value) l_after (volatile! p_after)]
        (HtmlValueInput/jinit_5 this @l_before (JR/fget (JR/scall 'HtmlInputData :jm_getInstance_0) :SUBMIT) @l_name @l_value @l_after) (jinitfields this))
  this)

(defn jnew_4 [p_before p_name p_value p_after ]
  (let [o (JR/alloc 'HtmlSubmitInput)] (jinit_4 o p_before p_name p_value p_after) o))



