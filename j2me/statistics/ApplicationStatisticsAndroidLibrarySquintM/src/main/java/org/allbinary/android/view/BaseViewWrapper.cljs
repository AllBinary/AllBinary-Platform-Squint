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
;; package org.allbinary.android.view

(ns BaseViewWrapper (:require-macros [JR]))

(JR/register 'BaseViewWrapper nil '[])

(def jsv_NULL_VIEW_WRAPPER (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NULL_VIEW_WRAPPER [] (JR/ensure-init jclinit-state jclinit) @jsv_NULL_VIEW_WRAPPER)
(defn jstatic_set_NULL_VIEW_WRAPPER [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NULL_VIEW_WRAPPER v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NULL_VIEW_WRAPPER (BaseViewWrapper/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'BaseViewWrapper)] (jinit_0 o) o))

    
(defn jm_invalidate_0 [this]
  (let []
        nil))

    
(defn jm_postInvalidate_0 [this]
  (let []
        nil))



