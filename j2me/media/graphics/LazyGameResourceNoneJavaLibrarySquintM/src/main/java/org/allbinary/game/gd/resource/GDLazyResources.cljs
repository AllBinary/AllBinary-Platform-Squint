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
;; package org.allbinary.game.gd.resource

(ns GDLazyResources (:require-macros [JR]))

(JR/register 'GDLazyResources nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (GDLazyResources/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :imageResourceWidthArray nil)
  (JR/fdefault this :imageResourceHeightArray nil)
  (JR/fdefault this :requiredResourcesBeforeLoadingArray nil)
    (JR/fset this :imageResourceWidthArray (JR/afrom "INT" 1 []))
    (JR/fset this :imageResourceHeightArray (JR/afrom "INT" 1 []))
    (JR/fset this :requiredResourcesBeforeLoadingArray (JR/afrom "String" 1 []))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'GDLazyResources)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (GDLazyResources/jstatic_instance)))



