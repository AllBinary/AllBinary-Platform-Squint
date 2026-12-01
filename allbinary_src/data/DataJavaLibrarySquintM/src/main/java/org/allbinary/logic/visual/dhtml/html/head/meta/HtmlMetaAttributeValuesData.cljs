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

(ns HtmlMetaAttributeValuesData (:require-macros [JR]))

(JR/register 'HtmlMetaAttributeValuesData nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (HtmlMetaAttributeValuesData/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :ABSTRACT nil)
  (JR/fdefault this :DESCRIPTION nil)
  (JR/fdefault this :KEYWORDS nil)
    (JR/fset this :ABSTRACT "abstract")
    (JR/fset this :DESCRIPTION "description")
    (JR/fset this :KEYWORDS "keywords")
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (HtmlMetaAttributeValuesData/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'HtmlMetaAttributeValuesData)] (jinit_0 o) o))



