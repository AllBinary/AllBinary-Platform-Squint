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

(ns HtmlLengthInput (:require-macros [JR]))

(JR/register 'HtmlLengthInput 'HtmlValueInput '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :MAXLENGTH nil)
  (JR/fdefault this :SIZE nil)
  (JR/fdefault this :length nil)
  (JR/fdefault this :size nil)
    (JR/fset this :MAXLENGTH "MAXLENGTH")
    (JR/fset this :SIZE "SIZE")
  this)

    
(defn jinit_5 [this p_before p_type p_name p_value p_after]
  (let [ l_before (volatile! p_before) l_type (volatile! p_type) l_name (volatile! p_name) l_value (volatile! p_value) l_after (volatile! p_after)]
        (HtmlValueInput/jinit_5 this @l_before @l_type @l_name @l_value @l_after) (jinitfields this))
  this)

(defn jnew_5 [p_before p_type p_name p_value p_after ]
  (let [o (JR/alloc 'HtmlLengthInput)] (jinit_5 o p_before p_type p_name p_value p_after) o))

    
(defn jm_setMaxLength_1 [this p_length]
  (let [ l_length (volatile! p_length)]
        (JR/fset this :length (JR/new-string (JR/to-string-of @l_length)))
        (JR/invoke this :jm_addAttribute_2 (JR/fget this :MAXLENGTH) (JR/alen this))))
(JR/signature 'HtmlLengthInput :jm_setMaxLength_1 "Ljava/lang/Integer;" 'jm_setMaxLength_1)

    
(defn jm_setSize_1 [this p_size]
  (let [ l_size (volatile! p_size)]
        (JR/fset this :size (JR/new-string (JR/to-string-of @l_size)))
        (JR/invoke this :jm_addAttribute_2 (JR/fget this :MAXLENGTH) (JR/fget this :size))))
(JR/signature 'HtmlLengthInput :jm_setSize_1 "Ljava/lang/Integer;" 'jm_setSize_1)



