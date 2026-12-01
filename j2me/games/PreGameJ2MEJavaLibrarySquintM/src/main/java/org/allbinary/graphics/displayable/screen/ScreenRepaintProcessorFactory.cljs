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
;; package org.allbinary.graphics.displayable.screen

(ns ScreenRepaintProcessorFactory (:require-macros [JR]))

(JR/register 'ScreenRepaintProcessorFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (ScreenRepaintProcessorFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ScreenRepaintProcessorFactory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ScreenRepaintProcessorFactory)] (jinit_0 o) o))

    
(defn jm_create_1 [this p_displayable]
  (let [ l_displayable (volatile! p_displayable)]
        (if (not (JR/scall 'J2MEUtil :jm_isJ2ME_0))
            (do
            (ScreenRepaintProcessor/jnew_1 @l_displayable))
            (do
            (JR/scall 'Processor :jm_getInstance_0)))))
(JR/signature 'ScreenRepaintProcessorFactory :jm_create_1 "Ljavax/microedition/lcdui/Displayable;" 'jm_create_1)



