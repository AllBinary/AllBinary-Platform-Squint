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
;; package org.allbinary

(ns PostGameCommandFactory (:require-macros [JR]))

(JR/register 'PostGameCommandFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (PostGameCommandFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'PostGameCommandFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (PostGameCommandFactory/jstatic_instance)))

    
(defn jm_addCommands_1 [this p_canvas]
  (let [ l_canvas (volatile! p_canvas)]
        (JR/invoke (JR/scall 'MultiPlayerGameFeatureFactory :jm_getInstance_0) :jm_addCommands_1 @l_canvas)))
(JR/signature 'PostGameCommandFactory :jm_addCommands_1 "Lorg/allbinary/graphics/displayable/MyCanvas;" 'jm_addCommands_1)



