;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2025 AllBinary 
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
;; package org.allbinary.data.tree.dom

(ns URIResolverStrings (:require-macros [JR]))

(JR/register 'URIResolverStrings nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (URIResolverStrings/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :IMPORT_URL nil)
  (JR/fdefault this :ATTEMPT nil)
  (JR/fdefault this :BASE nil)
  (JR/fdefault this :NEW_PATH nil)
  (JR/fdefault this :NOTE nil)
  (JR/fdefault this :URL_GLOBAL nil)
  (JR/fdefault this :REQUIRED_EXTENSION nil)
  (JR/fdefault this :RESOLVE nil)
    (JR/fset this :IMPORT_URL "/{import url}")
    (JR/fset this :ATTEMPT "attempt to use xsl:import: href=")
    (JR/fset this :BASE "\nBase= ")
    (JR/fset this :NEW_PATH "\nNew path= ")
    (JR/fset this :NOTE "\nNote: ")
    (JR/fset this :URL_GLOBAL " is a urlglobal")
    (JR/fset this :REQUIRED_EXTENSION "\nRequired Extension: ")
    (JR/fset this :RESOLVE "resolve")
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'URIResolverStrings)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (URIResolverStrings/jstatic_instance)))



