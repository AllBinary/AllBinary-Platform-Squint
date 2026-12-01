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

(ns HtmlInputData (:require-macros [JR]))

(JR/register 'HtmlInputData nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (HtmlInputData/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :TEXT nil)
  (JR/fdefault this :RADIO nil)
  (JR/fdefault this :CHECKBOX nil)
  (JR/fdefault this :HIDDEN nil)
  (JR/fdefault this :IMAGE nil)
  (JR/fdefault this :PASSWORD nil)
  (JR/fdefault this :RESET nil)
  (JR/fdefault this :SUBMIT nil)
  (JR/fdefault this :TYPES nil)
    (JR/fset this :TEXT "text")
    (JR/fset this :RADIO "radio")
    (JR/fset this :CHECKBOX "checkbox")
    (JR/fset this :HIDDEN "hidden")
    (JR/fset this :IMAGE "image")
    (JR/fset this :PASSWORD "password")
    (JR/fset this :RESET "reset")
    (JR/fset this :SUBMIT "submit")
    (JR/fset this :TYPES (JR/afrom "String" 1 [(JR/fget this :TEXT) (JR/fget this :RADIO) (JR/fget this :CHECKBOX) (JR/fget this :HIDDEN) (JR/fget this :IMAGE) (JR/fget this :PASSWORD) (JR/fget this :RADIO) (JR/fget this :RESET) (JR/fget this :SUBMIT)]))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'HtmlInputData)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (HtmlInputData/jstatic_instance)))



