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
;; package org.allbinary.logic.io

(ns InputOutputTypeData (:require-macros [JR]))

(JR/register 'InputOutputTypeData nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (InputOutputTypeData/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :NAME nil)
  (JR/fdefault this :FILE nil)
  (JR/fdefault this :RESPONSE nil)
  (JR/fdefault this :DB nil)
  (JR/fdefault this :JSP nil)
  (JR/fdefault this :JSP_FRAGMENT nil)
  (JR/fdefault this :PHP nil)
  (JR/fdefault this :ASP nil)
  (JR/fdefault this :PL nil)
  (JR/fdefault this :DEFAULT nil)
  (JR/fdefault this :DEFAULT_FRAGMENT nil)
    (JR/fset this :NAME "INPUT_OUTPUT_TYPE_NAME")
    (JR/fset this :FILE "INPUT_OUTPUT_TYPE_FILE")
    (JR/fset this :RESPONSE "INPUT_OUTPUT_TYPE_RESPONSE")
    (JR/fset this :DB "INPUT_OUTPUT_TYPE_DB")
    (JR/fset this :JSP "jsp")
    (JR/fset this :JSP_FRAGMENT "jspf")
    (JR/fset this :PHP "php")
    (JR/fset this :ASP "asp")
    (JR/fset this :PL "pl")
    (JR/fset this :DEFAULT (JR/fget this :JSP))
    (JR/fset this :DEFAULT_FRAGMENT (JR/fget this :JSP_FRAGMENT))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (InputOutputTypeData/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'InputOutputTypeData)] (jinit_0 o) o))



