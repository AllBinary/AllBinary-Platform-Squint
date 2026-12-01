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
;; package org.allbinary.logic.visual.dhtml.html.head.meta

(ns HtmlMetaAttributeData (:require-macros [JR]))

(JR/register 'HtmlMetaAttributeData nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :id 0)
  (JR/fdefault this :name nil)
  this)

    
(defn jinit_2 [this p_id p_value]
  (let [ l_id (volatile! p_id) l_value (volatile! p_value)]
    nil (jinitfields this)
        (JR/fset this :name @l_value)
        (JR/fset this :id @l_id))
  this)

(defn jnew_2 [p_id p_value ]
  (let [o (JR/alloc 'HtmlMetaAttributeData)] (jinit_2 o p_id p_value) o))

    
(defn jm_equals_1 [this p_htmlMetaAttributeData]
  (let [ l_htmlMetaAttributeData (volatile! p_htmlMetaAttributeData)]
        (if (JR/eq (JR/fget @l_htmlMetaAttributeData :id) (JR/fget this :id))
            (do
            true)
            (do
            false))))
(JR/signature 'HtmlMetaAttributeData :jm_equals_1 "Lorg/allbinary/logic/visual/dhtml/html/head/meta/HtmlMetaAttributeData;" 'jm_equals_1)

    
(defn jm_toString_0 [this]
  (let []
        (JR/fget this :name)))



