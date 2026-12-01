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
;; package org.allbinary.android

(ns NullParcelable (:require-macros [JR]))

(JR/register 'NullParcelable nil '[Parcelable])

(def jsv_NULL_PARCELABLE (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NULL_PARCELABLE [] (JR/ensure-init jclinit-state jclinit) @jsv_NULL_PARCELABLE)
(defn jstatic_set_NULL_PARCELABLE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NULL_PARCELABLE v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NULL_PARCELABLE (NullParcelable/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'NullParcelable)] (jinit_0 o) o))

    
(defn jm_describeContents_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_writeToParcel_2 [this p_dest p_flags]
  (let [ l_dest (volatile! p_dest) l_flags (volatile! p_flags)]
        nil))
(JR/signature 'NullParcelable :jm_writeToParcel_2 "Landroid/os/Parcel;I" 'jm_writeToParcel_2)



