;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2022 AllBinary 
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
;; package org.allbinary.emulator.swt

(ns SWTProcessor (:require-macros [JR]))

(JR/register 'SWTProcessor nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (SWTProcessor/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :runnable nil)
    (JR/fset this :runnable (JR/scall 'NullRunnable :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (SWTProcessor/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'SWTProcessor)] (jinit_0 o) o))

    
(defn jm_process_1 [this p_display]
  (let [ l_display (volatile! p_display)]
        (JR/invoke @l_display :jm_sleep_0)))
(JR/signature 'SWTProcessor :jm_process_1 "Lorg/eclipse/swt/widgets/Display;" 'jm_process_1)



