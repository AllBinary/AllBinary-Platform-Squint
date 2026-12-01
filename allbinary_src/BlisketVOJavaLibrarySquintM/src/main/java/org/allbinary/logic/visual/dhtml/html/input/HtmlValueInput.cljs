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

(ns HtmlValueInput (:require-macros [JR]))

(JR/register 'HtmlValueInput 'HtmlInput '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :value nil)
  (JR/fdefault this :VALUE nil)
    (JR/fset this :VALUE "VALUE")
  this)

    
(defn jinit_5 [this p_before p_type p_name p_value p_after]
  (let [ l_before (volatile! p_before) l_type (volatile! p_type) l_name (volatile! p_name) l_value (volatile! p_value) l_after (volatile! p_after) l_stringUtil (volatile! nil)]
        (HtmlInput/jinit_4 this @l_before @l_type @l_name @l_after) (jinitfields this)
        (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
        (JR/fset this :value (JR/fget @l_stringUtil :EMPTY_STRING))
        (JR/invoke this :jm_addAttribute_2 (JR/fget this :VALUE) @l_value))
  this)

(defn jnew_5 [p_before p_type p_name p_value p_after ]
  (let [o (JR/alloc 'HtmlValueInput)] (jinit_5 o p_before p_type p_name p_value p_after) o))



