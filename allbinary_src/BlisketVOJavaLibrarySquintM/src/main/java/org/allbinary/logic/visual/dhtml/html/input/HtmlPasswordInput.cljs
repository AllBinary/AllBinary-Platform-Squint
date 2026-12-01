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

(ns HtmlPasswordInput (:require-macros [JR]))

(JR/register 'HtmlPasswordInput 'HtmlLengthInput '[])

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
        (HtmlLengthInput/jinit_5 this @l_before (JR/fget (JR/scall 'HtmlInputData :jm_getInstance_0) :PASSWORD) @l_name @l_value @l_after) (jinitfields this)
        (JR/invoke this :jm_setSize_1 (long 32))
        (JR/invoke this :jm_setMaxLength_1 (long 128)))
  this)

(defn jnew_4 [p_before p_name p_value p_after ]
  (let [o (JR/alloc 'HtmlPasswordInput)] (jinit_4 o p_before p_name p_value p_after) o))



