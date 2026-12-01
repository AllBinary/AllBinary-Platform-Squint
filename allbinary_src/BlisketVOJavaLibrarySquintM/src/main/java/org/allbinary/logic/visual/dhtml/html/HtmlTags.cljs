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

(ns HtmlTags (:require-macros [JR]))

(JR/register 'HtmlTags nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :htmlTagVector nil)
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/fset this :htmlTagVector (BasicArrayListD/jnew_0)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'HtmlTags)] (jinit_0 o) o))

    
(defn jm_get_1 [this p_index]
  (let [ l_index (volatile! p_index)]
        (JR/invoke (JR/fget this :htmlTagVector) :jm_get_1 @l_index)))
(JR/signature 'HtmlTags :jm_get_1 "I" 'jm_get_1)

    
(defn jm_add_1 [this p_htmlTag]
  (let [ l_htmlTag (volatile! p_htmlTag)]
        (JR/invoke (JR/fget this :htmlTagVector) :jm_add_1 @l_htmlTag)))
(JR/signature 'HtmlTags :jm_add_1 "Lorg/allbinary/logic/visual/dhtml/html/HtmlTag;" 'jm_add_1)

    
(defn jm_size_0 [this]
  (let []
        (JR/invoke (JR/fget this :htmlTagVector) :jm_size_0)))



