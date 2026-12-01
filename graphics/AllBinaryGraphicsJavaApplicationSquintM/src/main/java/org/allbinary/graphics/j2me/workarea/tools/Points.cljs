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
;; package org.allbinary.graphics.j2me.workarea.tools

(ns Points (:require-macros [JR]))

(JR/register 'Points nil '[PointsInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :pointVector nil)
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/fset this :pointVector (BasicArrayListD/jnew_0)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'Points)] (jinit_0 o) o))

    
(defn jm_init_0 [this]
  (let []
        (JR/invoke (JR/fget this :pointVector) :jm_clear_0)))

    
(defn jm_getPoints_0 [this]
  (let []
        (JR/fget this :pointVector)))

    
(defn jm_addPoints_1 [this p_vector]
  (let [ l_vector (volatile! p_vector)]
        (JR/invoke (JR/fget this :pointVector) :jm_addAll2_1 @l_vector)))
(JR/signature 'Points :jm_addPoints_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_addPoints_1)

    
(defn jm_isValid_0 [this]
  (let []
        (if (> (JR/invoke (JR/fget this :pointVector) :jm_size_0) 1)
            (do
            true)
            (do
            false))))

    
(defn jm_getSize_0 [this]
  (let []
        (JR/invoke (JR/fget this :pointVector) :jm_size_0)))



