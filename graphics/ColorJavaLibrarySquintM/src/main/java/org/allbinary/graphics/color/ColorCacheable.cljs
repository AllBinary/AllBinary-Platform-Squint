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
;; package org.allbinary.graphics.color

(ns ColorCacheable (:require-macros [JR]))

(JR/register 'ColorCacheable nil '[CacheableInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :key nil)
  (JR/fdefault this :color nil)
  this)

    
(defn jinit_1 [this p_key]
  (let [ l_key (volatile! p_key)]
    nil (jinitfields this)
        (JR/fset this :key @l_key)
        (JR/fset this :color (JR/jvm-new java.awt.Color (JR/invoke @l_key :jm_intValue_0))))
  this)

(defn jnew_1 [p_key ]
  (let [o (JR/alloc 'ColorCacheable)] (jinit_1 o p_key) o))

    
(defn jm_getKey_0 [this]
  (let []
        (JR/fget this :key)))

    
(defn jm_getColor_0 [this]
  (let []
        (JR/fget this :color)))

    
(defn jm_setColor_1 [this p_color]
  (let [ l_color (volatile! p_color)]
        (JR/fset this :color @l_color)))
(JR/signature 'ColorCacheable :jm_setColor_1 "Ljava/awt/Color;" 'jm_setColor_1)



