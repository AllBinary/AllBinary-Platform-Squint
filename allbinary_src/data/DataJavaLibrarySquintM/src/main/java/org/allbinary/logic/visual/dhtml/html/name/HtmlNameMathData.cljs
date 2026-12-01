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
;; package org.allbinary.logic.visual.dhtml.html.name

(ns HtmlNameMathData (:require-macros [JR]))

(JR/register 'HtmlNameMathData nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (HtmlNameMathData/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :EQUALS nil)
  (JR/fdefault this :PLUS nil)
  (JR/fdefault this :MINUS nil)
  (JR/fdefault this :DIVIDE nil)
  (JR/fdefault this :MULTIPLY nil)
    (JR/fset this :EQUALS "_EQUALS_")
    (JR/fset this :PLUS "_PLUS_")
    (JR/fset this :MINUS "_MINUS_")
    (JR/fset this :DIVIDE "_DIVIDE_")
    (JR/fset this :MULTIPLY "_MULTIPLY_")
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (HtmlNameMathData/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'HtmlNameMathData)] (jinit_0 o) o))



