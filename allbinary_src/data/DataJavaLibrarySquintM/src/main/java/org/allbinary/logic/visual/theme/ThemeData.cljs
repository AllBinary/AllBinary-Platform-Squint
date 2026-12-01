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
;; package org.allbinary.logic.visual.theme

(ns ThemeData (:require-macros [JR]))

(JR/register 'ThemeData nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (ThemeData/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :NAME nil)
  (JR/fdefault this :PATH nil)
  (JR/fdefault this :PREVIEW_IMAGE_NAME nil)
  (JR/fdefault this :PREVIEW_IMAGE_PATH nil)
    (JR/fset this :NAME "THEME_NAME")
    (JR/fset this :PATH "THEME_PATH")
    (JR/fset this :PREVIEW_IMAGE_NAME "THEME_PREVIEW_IMAGE_NAME")
    (JR/fset this :PREVIEW_IMAGE_PATH "THEME_PREVIEW_IMAGE_PATH")
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ThemeData/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ThemeData)] (jinit_0 o) o))



