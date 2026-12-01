;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2002 AllBinary 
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
;; package org.allbinary.logic.control.crypt.jcehelper

(ns KeySpecFactory (:require-macros [JR]))

(JR/register 'KeySpecFactory nil '[])

(def jsv_DES (atom nil))
(def jsv_DESEDE (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_DES [] (JR/ensure-init jclinit-state jclinit) @jsv_DES)
(defn jstatic_set_DES [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_DES v))
(defn jstatic_DESEDE [] (JR/ensure-init jclinit-state jclinit) @jsv_DESEDE)
(defn jstatic_set_DESEDE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_DESEDE v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_DES "DES")
    (reset! jsv_DESEDE "DESede")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'KeySpecFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_2 [p_algorithm p_keyData]
  (let [this nil l_algorithm (volatile! p_algorithm) l_keyData (volatile! p_keyData)]
        nil))



