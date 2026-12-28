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
;; package org.allbinary.graphics

(ns ResizableListenerHandler (:require-macros [JR]))

(JR/register 'ResizableListenerHandler nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (ResizableListenerHandler/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
    (JR/fset this :lockObject (JR/jvm-new java.lang.Object))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'ResizableListenerHandler)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ResizableListenerHandler/jstatic_instance)))

    
(defn jm_setListener_1 [this p_resizableListenerInterface]
  (let [ l_resizableListenerInterface p_resizableListenerInterface]
        nil))
(JR/signature 'ResizableListenerHandler :jm_setListener_1 "Lorg/allbinary/graphics/ResizableListenerInterface;" 'jm_setListener_1)

    
(defn jm_fire_1 [this p_isFullScreen]
  (let [ l_isFullScreen p_isFullScreen]
        nil))
(JR/signature 'ResizableListenerHandler :jm_fire_1 "Z" 'jm_fire_1)

    
(defn jm_fireEvent_1 [this p_value]
  (let [ l_value p_value]
        (JR/locking (JR/fget this :lockObject)
            nil)))
(JR/signature 'ResizableListenerHandler :jm_fireEvent_1 "Z" 'jm_fireEvent_1)



