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
;; package org.allbinary.input.media.image

(ns InputImageType (:require-macros [JR]))

(JR/register 'InputImageType nil '[])

(def jsv_hashMap (atom nil))
(def jsv_TYPE_VECTOR (atom nil))
(def jsv_CAPTURE (atom nil))
(def jsv_COMPARISON (atom nil))
(def jsv_MOTION (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_hashMap [] (JR/ensure-init jclinit-state jclinit) @jsv_hashMap)
(defn jstatic_set_hashMap [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_hashMap v))
(defn jstatic_TYPE_VECTOR [] (JR/ensure-init jclinit-state jclinit) @jsv_TYPE_VECTOR)
(defn jstatic_set_TYPE_VECTOR [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_TYPE_VECTOR v))
(defn jstatic_CAPTURE [] (JR/ensure-init jclinit-state jclinit) @jsv_CAPTURE)
(defn jstatic_set_CAPTURE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CAPTURE v))
(defn jstatic_COMPARISON [] (JR/ensure-init jclinit-state jclinit) @jsv_COMPARISON)
(defn jstatic_set_COMPARISON [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_COMPARISON v))
(defn jstatic_MOTION [] (JR/ensure-init jclinit-state jclinit) @jsv_MOTION)
(defn jstatic_set_MOTION [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MOTION v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
    (reset! jsv_TYPE_VECTOR (BasicArrayListD/jnew_0))
    (reset! jsv_CAPTURE (InputImageType/jnew_2 "Capture" 0))
    (reset! jsv_COMPARISON (InputImageType/jnew_2 "Comparison" 1))
    (reset! jsv_MOTION (InputImageType/jnew_2 "Motion" 2))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :name nil)
  (JR/fdefault this :index 0)
  this)

    
(defn jinit_2 [this p_name p_index]
  (let [ l_name (volatile! p_name) l_index (volatile! p_index)]
    nil (jinitfields this)
        (JR/fset this :name @l_name)
        (JR/fset this :index @l_index)
        (JR/invoke (InputImageType/jstatic_TYPE_VECTOR) :jm_add_1 this)
        (JR/invoke (InputImageType/jstatic_hashMap) :jm_put_2 (JR/invoke this :jm_getName_0) this))
  this)

(defn jnew_2 [p_name p_index ]
  (let [o (JR/alloc 'InputImageType)] (jinit_2 o p_name p_index) o))

    
(defn jm_toString_0 [this]
  (let []
        (str (JR/s "ImageType: ") (JR/s (JR/invoke this :jm_getName_0)))))

    
(defn jm_getName_0 [this]
  (let []
        (JR/fget this :name)))

    
(defn jm_getInstance_1 [p_imageTypeString]
  (let [this nil l_imageTypeString (volatile! p_imageTypeString)]
        (JR/invoke (InputImageType/jstatic_hashMap) :jm_get_1 @l_imageTypeString)))

    
(defn jm_getAllAsVector_0 []
  (let [this nil]
        (InputImageType/jstatic_TYPE_VECTOR)))

    
(defn jm_getIndex_0 [this]
  (let []
        (JR/fget this :index)))



