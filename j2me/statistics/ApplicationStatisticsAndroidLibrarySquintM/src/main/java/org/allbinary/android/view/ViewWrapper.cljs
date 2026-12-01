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

(ns ViewWrapper (:require-macros [JR]))

(JR/register 'ViewWrapper 'BaseViewWrapper '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :view nil)
  this)

    
(defn jinit_1 [this p_view]
  (let [ l_view (volatile! p_view)]
    (BaseViewWrapper/jinit_0 this) (jinitfields this)
        (JR/fset this :view @l_view))
  this)

(defn jnew_1 [p_view ]
  (let [o (JR/alloc 'ViewWrapper)] (jinit_1 o p_view) o))

    
(defn jm_invalidate_0 [this]
  (let []
        (JR/invoke (JR/fget this :view) :jm_invalidate_0)))

    
(defn jm_postInvalidate_0 [this]
  (let []
        (JR/invoke (JR/fget this :view) :jm_postInvalidate_0)))



