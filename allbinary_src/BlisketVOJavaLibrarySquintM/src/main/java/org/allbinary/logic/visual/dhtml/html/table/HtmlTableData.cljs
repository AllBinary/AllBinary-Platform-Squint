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
;; package org.allbinary.logic.visual.dhtml.html.table

(ns HtmlTableData (:require-macros [JR]))

(JR/register 'HtmlTableData nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (HtmlTableData/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :LEFT nil)
  (JR/fdefault this :RIGHT nil)
  (JR/fdefault this :NONE nil)
  (JR/fdefault this :TOP nil)
  (JR/fdefault this :BOTTOM nil)
  (JR/fdefault this :TOPBOT nil)
  (JR/fdefault this :SIDES nil)
  (JR/fdefault this :ALL nil)
  (JR/fdefault this :BORDERED nil)
  (JR/fdefault this :BASIC nil)
  (JR/fdefault this :ROWS nil)
  (JR/fdefault this :FRAMES nil)
    (JR/fset this :LEFT (JR/fget (JR/scall 'CommonStrings :jm_getInstance_0) :LEFT))
    (JR/fset this :RIGHT (JR/fget (JR/scall 'CommonStrings :jm_getInstance_0) :RIGHT))
    (JR/fset this :NONE "none")
    (JR/fset this :TOP "top")
    (JR/fset this :BOTTOM "bottom")
    (JR/fset this :TOPBOT "topbot")
    (JR/fset this :SIDES "sides")
    (JR/fset this :ALL "all")
    (JR/fset this :BORDERED "border")
    (JR/fset this :BASIC "basic")
    (JR/fset this :ROWS "rows")
    (JR/fset this :FRAMES (JR/afrom "String" 1 [(JR/fget this :NONE) (JR/fget this :TOP) (JR/fget this :BOTTOM) (JR/fget this :TOPBOT) (JR/fget this :SIDES) (JR/fget this :ALL) (JR/fget this :BORDERED)]))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'HtmlTableData)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (HtmlTableData/jstatic_instance)))



